package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.JTableHeader;
import java.awt.*;

public final class UITheme {

    private UITheme() {}

    // Palette académique
    public static final Color BG = new Color(245, 247, 250);
    public static final Color NAVY = new Color(14, 41, 77);
    public static final Color BLUE = new Color(17, 85, 156);
    public static final Color BORDER = new Color(205, 214, 226);
    public static final Color TEXT = new Color(30, 30, 30);
    public static final Color MUTED = new Color(90, 90, 90);

    public static final Font FONT = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 13);

    // ---- Styles de base ----
    public static void applyInternalFrame(JInternalFrame f) {
        f.getContentPane().setBackground(BG);
        f.setClosable(true);
        f.setIconifiable(true);
        f.setMaximizable(true);
        f.setResizable(true);
    }

    public static void applyFrame(JFrame f) {
        f.getContentPane().setBackground(BG);
    }

    public static void stylePanel(JPanel p) {
        p.setBackground(BG);
    }

    public static void styleCard(JPanel p) {
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(12, 12, 12, 12)
        ));
    }

    public static void styleLabel(JLabel l) {
        l.setFont(FONT);
        l.setForeground(MUTED);
    }

    public static void styleField(JTextField f) {
        f.setFont(FONT);
        f.setForeground(TEXT);
        f.setBackground(Color.WHITE);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(8, 10, 8, 10)
        ));
    }

    public static void stylePassword(JPasswordField f) {
        f.setFont(FONT);
        f.setForeground(TEXT);
        f.setBackground(Color.WHITE);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(8, 10, 8, 10)
        ));
        f.setEchoChar('•');
    }

    public static void stylePrimaryButton(JButton b) {
        b.setFont(FONT_BOLD);
        b.setBackground(BLUE);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setOpaque(true);
    }

    public static void styleDangerButton(JButton b) {
        b.setFont(FONT_BOLD);
        b.setBackground(new Color(176, 0, 32));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setOpaque(true);
    }

    public static void styleTable(JTable t) {
        t.setFont(FONT);
        t.setRowHeight(26);
        t.setGridColor(BORDER);
        t.setShowGrid(true);

        JTableHeader h = t.getTableHeader();
        h.setFont(FONT_BOLD);
        h.setBackground(NAVY);
        h.setForeground(Color.WHITE);
    }

    public static void styleMenuBar(JMenuBar bar) {
        bar.setBackground(NAVY);
        bar.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        for (int i = 0; i < bar.getMenuCount(); i++) {
            JMenu m = bar.getMenu(i);
            if (m != null) {
                m.setForeground(Color.WHITE);
                m.setFont(FONT_BOLD);
                for (int j = 0; j < m.getItemCount(); j++) {
                    JMenuItem it = m.getItem(j);
                    if (it != null) it.setFont(FONT);
                }
            }
        }
    }
}