package advancedjavalab;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Lab6Scrollable extends JFrame {

    private final JTextField idField = new JTextField(14);
    private final JTextField nameField = new JTextField(14);
    private final JTextField priceField = new JTextField(14);
    private final JPanel buttons = new JPanel();
    private ResultSet rs;

    private interface Move {
        boolean apply() throws SQLException;
    }

    public Lab6Scrollable() {
        super("Data display form");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        addRow(0, "ID:", idField);
        addRow(1, "Name:", nameField);
        addRow(2, "Price:", priceField);

        addButton("First", () -> rs.first());
        addButton("Previous", () -> rs.previous() || rs.first());
        addButton("Next", () -> rs.next() || rs.last());
        addButton("Last", () -> rs.last());

        GridBagConstraints c = new GridBagConstraints();
        c.gridy = 3;
        c.gridwidth = 2;
        c.insets = new Insets(20, 10, 20, 10);
        add(buttons, c);

        pack();
        setLocationRelativeTo(null);
        loadProducts();
    }

    private void addRow(int row, String text, JTextField field) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row;
        c.insets = new Insets(10, 20, 0, 10);
        c.anchor = GridBagConstraints.WEST;
        add(new JLabel(text), c);

        c.gridx = 1;
        field.setEditable(false);
        add(field, c);
    }

    private void addButton(String text, Move move) {
        JButton button = new JButton(text);
        button.setEnabled(false);
        button.addActionListener(e -> show(move));
        buttons.add(button);
    }

    private void loadProducts() {
        try {
            // Left open for scrolling; released when the program exits.
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT id, name, price FROM products ORDER BY id",
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            rs = ps.executeQuery();

            if (!rs.isBeforeFirst()) {
                JOptionPane.showMessageDialog(this, "No product records found.");
                return;
            }
            for (java.awt.Component button : buttons.getComponents()) {
                button.setEnabled(true);
            }
            show(() -> rs.first());
        } catch (SQLException e) {
            showError(e);
        }
    }

    private void show(Move move) {
        try {
            if (move.apply()) {
                idField.setText(rs.getString("id"));
                nameField.setText(rs.getString("name"));
                priceField.setText(String.valueOf(rs.getDouble("price")));
            }
        } catch (SQLException e) {
            showError(e);
        }
    }

    private void showError(SQLException e) {
        JOptionPane.showMessageDialog(
                this, e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Lab6Scrollable().setVisible(true));
    }
}