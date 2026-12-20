package com.unpri.charactermanager.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class MainWindow extends JFrame {

    private static final int HIGH_LEVEL_THRESHOLD = 5;
    private static final String APP_VERSION = "v0.6";

    private final CharacterManager manager;

    private JPanel characterPanel;
    private JLabel countLabel;
    private JLabel statusLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager " + APP_VERSION);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        initComponents();

        pack();
        setMinimumSize(new Dimension(1000, 550));
        setLocationRelativeTo(null);
    }

    private void initComponents() {

        getContentPane().setBackground(AppTheme.BACKGROUND);

        add(createHeaderPanel(), BorderLayout.NORTH);

        // FORM TAMBAH KARAKTER - AP19
        CharacterFormPanel formPanel =
                new CharacterFormPanel(
                        manager,
                        this::refreshCharacterList
                );

        add(formPanel, BorderLayout.WEST);

        // DAFTAR KARAKTER - AP16
        add(createListArea(), BorderLayout.CENTER);

        // LEGENDA ROLE - AP16
        add(createLegendPanel(), BorderLayout.EAST);

        // STATUS BAR - AP16
        add(createStatusPanel(), BorderLayout.SOUTH);

        refreshCharacterList();
    }

    // HEADER
    private JPanel createHeaderPanel() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.SURFACE);
        header.setBorder(AppTheme.TITLE_BORDER);

        JLabel titleLabel =
                new JLabel("CHARACTER MANAGER");

        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.PRIMARY);

        countLabel = new JLabel();
        countLabel.setFont(AppTheme.BOLD_FONT);
        countLabel.setForeground(AppTheme.GOLD);

        header.add(titleLabel, BorderLayout.WEST);
        header.add(countLabel, BorderLayout.EAST);

        return header;
    }

    // AREA DAFTAR KARAKTER
    private JScrollPane createListArea() {

        characterPanel =
                new JPanel(new GridLayout(0, 1, 0, 8));

        characterPanel.setBackground(AppTheme.BACKGROUND);

        JPanel holder = new JPanel(new BorderLayout());
        holder.setBackground(AppTheme.BACKGROUND);
        holder.add(characterPanel, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(holder);

        scroll.setBorder(null);
        scroll.getViewport().setBackground(AppTheme.BACKGROUND);
        scroll.setPreferredSize(new Dimension(460, 350));

        return scroll;
    }

    // KARTU KARAKTER
    private JPanel createCharacterCard(Character character) {

        JPanel card = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 12, 10)
        );

        card.setBackground(
                AppTheme.colorFor(character.getType())
        );

        card.setOpaque(true);

        card.setBorder(
                AppTheme.borderFor(character.getType())
        );

        JLabel characterLabel = new JLabel(
                character.getName()
                + " | " + character.getType()
                + " | HP " + character.getHitPoints()
                + " | ATK " + character.getAttackPower()
        );

        characterLabel.setFont(AppTheme.NORMAL_FONT);
        characterLabel.setForeground(AppTheme.SURFACE);

        JLabel levelLabel =
                new JLabel("LEVEL " + character.getLevel());

        if (character.getLevel() >= HIGH_LEVEL_THRESHOLD) {

            levelLabel.setFont(AppTheme.BOLD_FONT);
            levelLabel.setForeground(AppTheme.GOLD);

        } else {

            levelLabel.setFont(AppTheme.NORMAL_FONT);
            levelLabel.setForeground(AppTheme.SURFACE);
        }

        String tooltip =
                "Nama: " + character.getName()
                + " | Role: " + character.getType()
                + " | HP: " + character.getHitPoints()
                + " | ATK: " + character.getAttackPower()
                + " | Level: " + character.getLevel();

        card.setToolTipText(tooltip);
        characterLabel.setToolTipText(tooltip);
        levelLabel.setToolTipText(tooltip);

        card.add(characterLabel);
        card.add(levelLabel);

        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));

        return card;
    }

    // LEGENDA ROLE
    private JPanel createLegendPanel() {

        JPanel legend = new JPanel();

        legend.setLayout(
                new BoxLayout(legend, BoxLayout.Y_AXIS)
        );

        legend.setBackground(AppTheme.SURFACE);

        legend.setBorder(
                BorderFactory.createEmptyBorder(15, 12, 15, 12)
        );

        JLabel legendTitle =
                new JLabel("ROLE KARAKTER");

        legendTitle.setFont(AppTheme.BOLD_FONT);
        legendTitle.setForeground(AppTheme.PRIMARY);
        legendTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        legend.add(legendTitle);
        legend.add(Box.createVerticalStrut(12));

        for (CharacterType type : CharacterType.values()) {

            JPanel chip =
                    new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));

            chip.setBackground(AppTheme.colorFor(type));
            chip.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel roleLabel = new JLabel(type.name());

            roleLabel.setFont(AppTheme.BOLD_FONT);
            roleLabel.setForeground(AppTheme.SURFACE);

            chip.add(roleLabel);
            chip.setToolTipText("Role: " + type.name());

            legend.add(chip);
            legend.add(Box.createVerticalStrut(6));
        }

        legend.add(Box.createVerticalGlue());

        return legend;
    }

    // STATUS BAR
    private JPanel createStatusPanel() {

        JPanel status = new JPanel(new BorderLayout());

        status.setBackground(AppTheme.BG_STATUS);

        status.setBorder(
                BorderFactory.createEmptyBorder(8, 16, 8, 16)
        );

        statusLabel = new JLabel();

        statusLabel.setFont(AppTheme.FONT_MONO);
        statusLabel.setForeground(AppTheme.TEXT_MUTED);

        JLabel versionLabel = new JLabel(APP_VERSION);

        versionLabel.setFont(AppTheme.FONT_MONO);
        versionLabel.setForeground(AppTheme.TEXT_MUTED);

        status.add(statusLabel, BorderLayout.WEST);
        status.add(versionLabel, BorderLayout.EAST);

        return status;
    }

    // REFRESH DAFTAR KARAKTER
    public void refreshCharacterList() {

        characterPanel.removeAll();

        for (Character character : manager.getAllCharacters()) {

            characterPanel.add(createCharacterCard(character));
        }

        countLabel.setText(
                manager.getTotalCharacters() + " karakter"
        );

        statusLabel.setText(
                "Total: " + manager.getTotalCharacters()
                + " karakter | Rata-rata level: "
                + String.format(
                        "%.2f",
                        manager.getAverageLevel()
                )
                + " | Siap"
        );

        characterPanel.revalidate();
        characterPanel.repaint();
    }
}
