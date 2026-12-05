package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {

    private final CharacterManager manager;
    private JPanel cardsPanel;
    private JLabel countLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager - AP19");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        createHeader();
        createCharacterArea();
        createFormArea();

        refreshList();
    }

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        JLabel title = new JLabel(
            "CHARACTER MANAGER",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));

        countLabel = new JLabel("Total Karakter: 0");

        header.add(title, BorderLayout.CENTER);
        header.add(countLabel, BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);
    }

    private void createCharacterArea() {

        cardsPanel = new JPanel(new GridLayout(0, 2, 10, 10));

        cardsPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        JScrollPane scrollPane = new JScrollPane(cardsPanel);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void createFormArea() {

        CharacterFormPanel formPanel =
            new CharacterFormPanel(manager, this::refreshList);

        add(formPanel, BorderLayout.SOUTH);
    }

    public void refreshList() {

        cardsPanel.removeAll();

        List<Character> characters =
            manager.getAllCharacters();

        for (Character character : characters) {

            JPanel card = new JPanel(new GridLayout(0, 1));

            card.setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.GRAY),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
                )
            );

            JLabel nameLabel = new JLabel(
                "Nama: " + character.getName()
            );

            JLabel typeLabel = new JLabel(
                "Role: " + character.getType()
            );

            JLabel levelLabel = new JLabel(
                "Level: " + character.getLevel()
            );

            card.add(nameLabel);
            card.add(typeLabel);
            card.add(levelLabel);

            cardsPanel.add(card);
        }

        countLabel.setText(
            "Total Karakter: " + manager.getTotalCharacters()
        );

        cardsPanel.revalidate();
        cardsPanel.repaint();
    }
}