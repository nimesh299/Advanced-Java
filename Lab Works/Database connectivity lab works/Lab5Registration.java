package advancedjavalab;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Lab5Registration extends JFrame {

    private final JTextField nameField = new JTextField(14);
    private final JTextField addressField = new JTextField(14);
    private final JTextField contactField = new JTextField(14);
    private final JTextField emailField = new JTextField(14);
    private final JComboBox<String> facultyBox =
            new JComboBox<>(new String[] {"", "BCA", "BIM", "BSc CSIT", "BBA", "BBS"});
    private final JComboBox<String> levelBox =
            new JComboBox<>(new String[] {"", "Bachelor", "Master"});

    public Lab5Registration() {
        super("Student Registration");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        JLabel heading = new JLabel("Student Registration Form");
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 14f));
        GridBagConstraints top = new GridBagConstraints();
        top.gridwidth = 2;
        top.insets = new Insets(15, 10, 15, 10);
        add(heading, top);
        addRow(1, "Name", nameField);
        addRow(2, "Address", addressField);
        addRow(3, "Contact", contactField);
        addRow(4, "Faculty", facultyBox);
        addRow(5, "Level", levelBox);
        addRow(6, "Email", emailField);
        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(e -> {
            try {
                submit();
            } catch (SQLException ex) {
                System.getLogger(Lab5Registration.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
        GridBagConstraints bottom = new GridBagConstraints();
        bottom.gridy = 7;
        bottom.gridwidth = 2;
        bottom.insets = new Insets(15, 10, 20, 10);
        add(submitButton, bottom);
        pack();
        setLocationRelativeTo(null);
    }

    private void addRow(int row, String text, JComponent input) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row;
        c.insets = new Insets(6, 30, 6, 10);
        c.anchor = GridBagConstraints.WEST;
        add(new JLabel(text), c);

        c.gridx = 1;
        c.insets = new Insets(6, 10, 6, 30);
        c.fill = GridBagConstraints.HORIZONTAL;
        add(input, c);
    }

    private void submit() throws SQLException {
        String[] values = {
            nameField.getText().trim(),
            addressField.getText().trim(),
            contactField.getText().trim(),
            (String) facultyBox.getSelectedItem(),
            (String) levelBox.getSelectedItem(),
            emailField.getText().trim()
        };

        String problem = validate(values);
        if (problem != null) {
            JOptionPane.showMessageDialog(this, problem);
            return;
        }

        Lab7PreparedStatement.insert(values);
        clearFields();
        new Lab5StudentView("Registered Students", Lab7PreparedStatement.findAll())
                .setVisible(true);
    }

    private String validate(String[] values) {
        for (String value : values) {
            if (value.isEmpty()) {
                return "All fields are required.";
            }
        }
        if (!values[2].matches("\\d{7,15}")) {
            return "Contact must be 7 to 15 digits.";
        }
        if (!values[5].matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            return "Enter a valid email address.";
        }
        return null;
    }

    private void clearFields() {
        nameField.setText("");
        addressField.setText("");
        contactField.setText("");
        emailField.setText("");
        facultyBox.setSelectedIndex(0);
        levelBox.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Lab5Registration().setVisible(true));
    }
}