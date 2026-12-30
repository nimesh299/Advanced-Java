package advancedjavalab;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Lab7CallableStatement {

    static List<Object[]> findKathmanduStudents() throws SQLException {
        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall("{CALL get_kathmandu_students()}");
             ResultSet rs = cs.executeQuery()) {

            return Lab7PreparedStatement.toRows(rs);
        }
    }

    private static void showStudents() {
        try {
            Lab5StudentView view =
                    new Lab5StudentView("Students from Kathmandu", findKathmanduStudents());
            view.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            view.setVisible(true);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    null, e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Lab7CallableStatement::showStudents);
    }
}