package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    // Menyimpan daftar karakter secara private
    private ArrayList<Character> characterList = new ArrayList<>();

    // 1. Menambahkan karakter dan menolak nama duplikat
    public boolean addCharacter(Character character) {
        if (character == null) {
            return false;
        }

        if (isNameTaken(character.getName())) {
            System.out.println("Karakter " + character.getName()
                    + " sudah ada!");
            return false;
        }

        characterList.add(character);
        System.out.println("Karakter " + character.getName()
                + " berhasil ditambahkan.");
        return true;
    }

    // 2. Mengecek apakah nama karakter sudah digunakan - AP19
    public boolean isNameTaken(String name) {
        if (name == null) {
            return false;
        }

        return findByName(name.trim()) != null;
    }

    // 3. Mencari karakter berdasarkan nama
    public Character findByName(String name) {
        if (name == null) {
            return null;
        }

        for (Character character : characterList) {
            if (character.getName() != null
                    && character.getName().equalsIgnoreCase(name.trim())) {
                return character;
            }
        }

        return null;
    }

    // 4. Menghapus karakter berdasarkan nama
    public boolean removeCharacter(String name) {
        Character character = findByName(name);

        if (character == null) {
            return false;
        }

        characterList.remove(character);
        return true;
    }

    // 5. Menghitung jumlah karakter
    public int getTotalCharacters() {
        return characterList.size();
    }

    // 6. Mengembalikan salinan daftar karakter
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characterList);
    }

    // 7. Menghitung rata-rata level
    public double getAverageLevel() {
        if (characterList.isEmpty()) {
            return 0;
        }

        int totalLevel = 0;

        for (Character character : characterList) {
            totalLevel += character.getLevel();
        }

        return (double) totalLevel / characterList.size();
    }

    // 8. Mencari semua karakter berdasarkan tipe
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> result = new ArrayList<>();

        if (type == null) {
            return result;
        }

        for (Character character : characterList) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    /**
     * Mencari karakter dengan attack power tertinggi.
     * @return karakter terkuat atau null jika daftar kosong.
     */
    public Character findStrongest() {
        if (characterList.isEmpty()) {
            return null;
        }

        Character strongest = characterList.get(0);

        for (Character character : characterList) {
            if (character.getAttackPower()
                    > strongest.getAttackPower()) {
                strongest = character;
            }
        }

        return strongest;
    }
}
