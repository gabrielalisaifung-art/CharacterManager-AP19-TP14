package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();

    public boolean isNameTaken(String name) {
        if (name == null) {
            return false;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }

        return false;
    }

    public void addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException(
                "Karakter tidak boleh null."
            );
        }

        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException(
                "Nama karakter sudah digunakan."
            );
        }

        // Validasi ulang dilakukan oleh Model.
        if (character.getType() == CharacterType.MAGE
                && character.getLevel() > 60) {
            throw new IllegalArgumentException(
                "Level maksimum untuk MAGE adalah 60."
            );
        }

        characters.add(character);
    }

    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getTotalCharacters() {
        return characters.size();
    }
}