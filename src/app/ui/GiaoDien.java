package app.ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

final class GiaoDien {
    static final Color NEN = new Color(242, 246, 250);
    static final Color CHU = new Color(28, 43, 64);
    static final Color PHU = new Color(87, 105, 126);
    static final Color XANH = new Color(18, 105, 151);
    static final Color DAM = new Color(20, 48, 75);
    private GiaoDien() {}

    static void caiDat() {
        UIManager.put("Label.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 14));
        UIManager.put("TextField.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("PasswordField.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("ComboBox.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("Table.font", new Font("Segoe UI", Font.PLAIN, 14));
    }
    static JLabel chu(String text, int size, int style, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", style, size));
        l.setForeground(color);
        return l;
    }
    static JPanel nen(Color color) {
        JPanel p = new JPanel();
        p.setBackground(color);
        return p;
    }
    static void dem(JComponent c, int top, int left, int bottom, int right) {
        c.setBorder(new EmptyBorder(top, left, bottom, right));
    }
    static JButton nut(String text, Color color) {
        JButton b = new JButton(text);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(10, 16, 10, 16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
    static JPanel truong(String label, JComponent field) {
        JPanel p = new JPanel(new BorderLayout(0, 5));
        p.setOpaque(false);
        p.add(chu(label, 13, Font.BOLD, PHU), BorderLayout.NORTH);
        p.add(field, BorderLayout.CENTER);
        field.setPreferredSize(new Dimension(180, 36));
        return p;
    }
    static JPanel the(LayoutManager layout) {
        JPanel p = new JPanel(layout);
        p.setBackground(Color.WHITE);
        dem(p, 20, 22, 20, 22);
        return p;
    }
}
