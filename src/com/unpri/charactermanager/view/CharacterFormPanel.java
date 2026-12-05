package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class CharacterFormPanel extends JPanel {

    private final CharacterManager manager;
    private final Runnable refreshCallback;

    private JTextField nameField;
    private JComboBox<CharacterType> roleCombo;
    private JSpinner levelSpinner;
    private JLabel messageLabel;

    private Border originalBorder;

    public CharacterFormPanel(
            CharacterManager manager,
            Runnable refreshCallback) {

        this.manager = manager;
        this.refreshCallback = refreshCallback;

        setLayout(new GridLayout(0, 2, 10, 10));
        setBorder(BorderFactory.createTitledBorder(
            "Tambah Karakter"
        ));

        createComponents();
    }

    private void createComponents() {

        nameField = new JTextField(15);

        roleCombo = new JComboBox<>(CharacterType.values());

        levelSpinner = new JSpinner(
            new SpinnerNumberModel(1, 1, 99, 1)
        );

        messageLabel = new JLabel(" ");

        originalBorder = nameField.getBorder();

        add(new JLabel("Nama Karakter:"));
        add(nameField);

        add(new JLabel("Role Karakter:"));
        add(roleCombo);

        add(new JLabel("Level:"));
        add(levelSpinner);

        JButton saveButton = new JButton("Tambah Karakter");

        add(new JLabel(" "));
        add(saveButton);

        add(new JLabel("Pesan:"));
        add(messageLabel);

        saveButton.addActionListener(e -> handleSave());

        nameField.addActionListener(e -> handleSave());
    }

    private String validateName(String name) {

        // 1. Pemeriksaan kelengkapan.
        if (name == null || name.trim().isEmpty()) {
            return "Nama karakter wajib diisi.";
        }

        String cleanedName = name.trim();

        // 2. Pemeriksaan panjang nama.
        if (cleanedName.length() < 2
                || cleanedName.length() > 20) {
            return "Nama harus terdiri dari 2 sampai 20 karakter.";
        }

        // 3. Pemeriksaan format nama.
        if (!cleanedName.matches("[a-zA-Z ]+")) {
            return "Nama hanya boleh berisi huruf dan spasi.";
        }

        // 4. Pemeriksaan nama duplikat.
        if (manager.isNameTaken(cleanedName)) {
            return "Nama karakter sudah digunakan.";
        }

        return null;
    }

    private void handleSave() {

        String name = nameField.getText().trim();

        String errorMessage = validateName(name);

        if (errorMessage != null) {
            showError(errorMessage);
            nameField.requestFocusInWindow();
            return;
        }

        try {
            // Memastikan nilai spinner sudah dikonfirmasi.
            levelSpinner.commitEdit();

            int level = (Integer) levelSpinner.getValue();

            CharacterType selectedType =
                (CharacterType) roleCombo.getSelectedItem();

            Character newCharacter = new Character(
                name,
                selectedType,
                level
            );

            // Tambahkan melalui Model.
            manager.addCharacter(newCharacter);

            showSuccess("Karakter berhasil ditambahkan.");

            nameField.setText("");
            roleCombo.setSelectedIndex(0);
            levelSpinner.setValue(1);

            if (refreshCallback != null) {
                refreshCallback.run();
            }

            nameField.requestFocusInWindow();

        } catch (java.text.ParseException ex) {
            showError("Level harus berupa angka yang valid.");
            levelSpinner.requestFocusInWindow();

        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
            nameField.requestFocusInWindow();
        }
    }

    private void showError(String message) {

        messageLabel.setText(message);
        messageLabel.setForeground(Color.RED);

        nameField.setBorder(
            BorderFactory.createLineBorder(Color.RED, 2)
        );
    }

    private void showSuccess(String message) {

        messageLabel.setText(message);
        messageLabel.setForeground(new Color(0, 128, 0));

        nameField.setBorder(originalBorder);
    }
}