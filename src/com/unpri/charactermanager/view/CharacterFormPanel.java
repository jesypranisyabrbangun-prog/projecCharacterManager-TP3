package com.unpri.charactermanager.view;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.Border;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class CharacterFormPanel extends JPanel {

    private final CharacterManager manager;
    private final Runnable onAdded;

    private final JTextField nameField;
    private final JComboBox<CharacterType> roleBox;
    private final JSpinner levelSpinner;
    private final JLabel messageLabel;

    private final Border normalBorder;

    public CharacterFormPanel(
            CharacterManager manager,
            Runnable onAdded) {

        this.manager = manager;
        this.onAdded = onAdded;

        setLayout(new BorderLayout(10, 10));
        setBackground(AppTheme.SURFACE);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.PRIMARY),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        setPreferredSize(new Dimension(250, 250));

        JLabel titleLabel = new JLabel("TAMBAH KARAKTER");
        titleLabel.setFont(AppTheme.BOLD_FONT);
        titleLabel.setForeground(AppTheme.PRIMARY);

        add(titleLabel, BorderLayout.NORTH);

        JPanel fieldsPanel = new JPanel(
                new GridLayout(0, 1, 5, 5)
        );

        fieldsPanel.setBackground(AppTheme.SURFACE);

        nameField = new JTextField();
        roleBox = new JComboBox<>(CharacterType.values());

        levelSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 99, 1)
        );

        normalBorder = nameField.getBorder();

        fieldsPanel.add(new JLabel("Nama Karakter"));
        fieldsPanel.add(nameField);

        fieldsPanel.add(new JLabel("Role"));
        fieldsPanel.add(roleBox);

        fieldsPanel.add(new JLabel("Level (1-99)"));
        fieldsPanel.add(levelSpinner);

        JButton saveButton = new JButton("Simpan");
        saveButton.setBackground(AppTheme.PRIMARY);
        saveButton.setForeground(AppTheme.SURFACE);
        saveButton.setFont(AppTheme.BOLD_FONT);
        saveButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        messageLabel = new JLabel(" ");
        messageLabel.setFont(AppTheme.NORMAL_FONT);

        JPanel bottomPanel = new JPanel(
                new GridLayout(2, 1, 5, 5)
        );

        bottomPanel.setBackground(AppTheme.SURFACE);
        bottomPanel.add(messageLabel);
        bottomPanel.add(saveButton);

        add(fieldsPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        saveButton.addActionListener(e -> onSave());

        nameField.addActionListener(e -> onSave());
    }

    // Menyimpan karakter baru - AP19
    private void onSave() {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            showError("Nama tidak boleh kosong!");
            nameField.requestFocus();
            return;
        }

        if (name.length() < 3) {
            showError("Nama minimal 3 karakter!");
            nameField.requestFocus();
            return;
        }

        if (name.length() > 20) {
            showError("Nama maksimal 20 karakter!");
            nameField.requestFocus();
            return;
        }

        if (!name.matches("[A-Za-z ]+")) {
            showError("Nama hanya boleh huruf dan spasi!");
            nameField.requestFocus();
            return;
        }

        if (manager.isNameTaken(name)) {
            showError("Nama karakter sudah digunakan!");
            nameField.requestFocus();
            return;
        }

        try {
            levelSpinner.commitEdit();

            CharacterType type =
                    (CharacterType) roleBox.getSelectedItem();

            int level =
                    (Integer) levelSpinner.getValue();

            Character character =
                    new Character(name, type, level);

            if (!manager.addCharacter(character)) {
                showError("Gagal menambahkan karakter!");
                return;
            }

            showSuccess("Karakter berhasil ditambahkan!");

            nameField.setText("");
            roleBox.setSelectedIndex(0);
            levelSpinner.setValue(1);

            if (onAdded != null) {
                onAdded.run();
            }

            nameField.requestFocus();

        } catch (IllegalArgumentException
                | java.text.ParseException ex) {

            showError(ex.getMessage());
        }
    }

    // Menampilkan pesan kesalahan
    private void showError(String message) {

        messageLabel.setText(message);
        messageLabel.setForeground(AppTheme.ERROR);

        nameField.setBorder(
                BorderFactory.createLineBorder(
                        AppTheme.ERROR, 2
                )
        );
    }

    // Menampilkan pesan berhasil
    private void showSuccess(String message) {

        messageLabel.setText(message);
        messageLabel.setForeground(AppTheme.SUCCESS);

        nameField.setBorder(normalBorder);
    }
}
