
package studentmanagement;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class StudentForm extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JTextField addressField;
    private JTextField contactField;
    private JTextField emailField;
    private JTextField facultyField;
    private JTextField semesterField;
    private JTextField searchField;

    private JComboBox<String> genderBox;

    private JTable studentTable;
    private DefaultTableModel tableModel;

    private final StudentManagement management;

    public StudentForm() {

        management = new StudentManagement();

        setTitle("Student Registration and Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        createForm();
        createTable();
        createButtons();

        loadStudents();

        setLocationRelativeTo(null);
    }

    private void createForm() {

        JPanel formPanel = new JPanel(new GridLayout(4, 4, 10, 10));

        formPanel.setBorder(
                BorderFactory.createTitledBorder("Student Details")
        );

        idField = new JTextField();
        nameField = new JTextField();
        addressField = new JTextField();
        contactField = new JTextField();
        emailField = new JTextField();
        facultyField = new JTextField();
        semesterField = new JTextField();

        idField.setEditable(true);

        genderBox = new JComboBox<>(
                new String[]{"Select Gender", "Male", "Female", "Other"}
        );

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Student Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderBox);

        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);

        formPanel.add(new JLabel("Contact:"));
        formPanel.add(contactField);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);

        formPanel.add(new JLabel("Faculty:"));
        formPanel.add(facultyField);

        formPanel.add(new JLabel("Semester:"));
        formPanel.add(semesterField);

        add(formPanel, BorderLayout.NORTH);
    }

    private void createTable() {

        String[] columns = {
            "ID",
            "Name",
            "Gender",
            "Address",
            "Contact",
            "Email",
            "Faculty",
            "Semester"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);

        studentTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        studentTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                fillFormFromTable();
            }
        });

        JScrollPane scrollPane = new JScrollPane(studentTable);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Student Records")
        );

        add(scrollPane, BorderLayout.CENTER);
    }

    private void createButtons() {

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton saveButton = new JButton("Save");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");
        JButton refreshButton = new JButton("Refresh");

        buttonPanel.add(saveButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        JPanel searchPanel = new JPanel(new FlowLayout());

        searchField = new JTextField(20);

        JButton searchButton = new JButton("Search");

        searchPanel.add(new JLabel("Search by ID or Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(searchPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        saveButton.addActionListener(e -> saveStudent());

        updateButton.addActionListener(e -> updateStudent());

        deleteButton.addActionListener(e -> deleteStudent());

        clearButton.addActionListener(e -> clearFields());

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadStudents();
        });

        searchButton.addActionListener(e -> searchStudents());
    }

    private boolean validateForm() {

        if (nameField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter student name."
            );

            nameField.requestFocus();
            return false;
        }

        if (genderBox.getSelectedIndex() == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select gender."
            );

            return false;
        }

        if (addressField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter student address."
            );

            addressField.requestFocus();
            return false;
        }

        if (contactField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter contact number."
            );

            contactField.requestFocus();
            return false;
        }

        if (emailField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter email address."
            );

            emailField.requestFocus();
            return false;
        }

        if (facultyField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter faculty."
            );

            facultyField.requestFocus();
            return false;
        }

        if (semesterField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter semester."
            );

            semesterField.requestFocus();
            return false;
        }

        return true;
    }

   private void saveStudent() {

    if (!validateForm()) {
        return;
    }

    int id;

    try {
        id = Integer.parseInt(idField.getText().trim());

        if (id <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Student ID must be greater than zero."
            );
            return;
        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(
                this,
                "Please enter a valid numeric Student ID."
        );
        idField.requestFocus();
        return;
    }

    try {

        boolean result = management.addStudent(
                id,
                nameField.getText().trim(),
                genderBox.getSelectedItem().toString(),
                addressField.getText().trim(),
                contactField.getText().trim(),
                emailField.getText().trim(),
                facultyField.getText().trim(),
                semesterField.getText().trim()
        );

        if (result) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student registered successfully."
            );

            clearFields();
            loadStudents();
        }

    } catch (SQLException e) {

        if ("23000".equals(e.getSQLState())) {

            JOptionPane.showMessageDialog(
                    this,
                    "This Student ID already exists. Please enter another ID.",
                    "Duplicate Student ID",
                    JOptionPane.WARNING_MESSAGE
            );

        } else {
            showError(e);
        }
    }
}

    private void updateStudent() {

        if (idField.getText().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student from the table."
            );

            return;
        }

        if (!validateForm()) {
            return;
        }

        int id = Integer.parseInt(idField.getText());

        try {

            boolean result = management.updateStudent(
                    id,
                    nameField.getText().trim(),
                    genderBox.getSelectedItem().toString(),
                    addressField.getText().trim(),
                    contactField.getText().trim(),
                    emailField.getText().trim(),
                    facultyField.getText().trim(),
                    semesterField.getText().trim()
            );

            if (result) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student updated successfully."
                );

                clearFields();
                loadStudents();
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void deleteStudent() {

        if (idField.getText().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student from the table."
            );

            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(idField.getText());

        try {

            boolean result = management.deleteStudent(id);

            if (result) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student deleted successfully."
                );

                clearFields();
                loadStudents();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Student record not found."
                );
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void loadStudents() {

        try {

            List<Object[]> students = management.getAllStudents();

            tableModel.setRowCount(0);

            for (Object[] student : students) {
                tableModel.addRow(student);
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void searchStudents() {

        String keyword = searchField.getText().trim();

        try {

            List<Object[]> students =
                    management.searchStudents(keyword);

            tableModel.setRowCount(0);

            for (Object[] student : students) {
                tableModel.addRow(student);
            }

            if (students.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No matching student records found."
                );
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    private void fillFormFromTable() {

        int selectedRow = studentTable.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

        idField.setText(
                tableModel.getValueAt(selectedRow, 0).toString()
        );

        nameField.setText(
                tableModel.getValueAt(selectedRow, 1).toString()
        );

        genderBox.setSelectedItem(
                tableModel.getValueAt(selectedRow, 2).toString()
        );

        addressField.setText(
                tableModel.getValueAt(selectedRow, 3).toString()
        );

        contactField.setText(
                tableModel.getValueAt(selectedRow, 4).toString()
        );

        emailField.setText(
                tableModel.getValueAt(selectedRow, 5).toString()
        );

        facultyField.setText(
                tableModel.getValueAt(selectedRow, 6).toString()
        );

        semesterField.setText(
                tableModel.getValueAt(selectedRow, 7).toString()
        );
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        addressField.setText("");
        contactField.setText("");
        emailField.setText("");
        facultyField.setText("");
        semesterField.setText("");

        genderBox.setSelectedIndex(0);

        studentTable.clearSelection();
        nameField.requestFocus();
    }

    private void showError(SQLException e) {

        JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
