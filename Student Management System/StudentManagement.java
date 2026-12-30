
package studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentManagement {

    public boolean addStudent(
        int id,
        String name,
        String gender,
        String address,
        String contact,
        String email,
        String faculty,
        String semester
) throws SQLException {

    String sql = "INSERT INTO students "
            + "(id, name, gender, address, contact, email, faculty, semester) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, gender);
        ps.setString(4, address);
        ps.setString(5, contact);
        ps.setString(6, email);
        ps.setString(7, faculty);
        ps.setString(8, semester);

        return ps.executeUpdate() > 0;
    }
}

    public List<Object[]> getAllStudents() throws SQLException {

        List<Object[]> students = new ArrayList<>();

        String sql = "SELECT * FROM students ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Object[] student = {
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("gender"),
                    rs.getString("address"),
                    rs.getString("contact"),
                    rs.getString("email"),
                    rs.getString("faculty"),
                    rs.getString("semester")
                };

                students.add(student);
            }
        }

        return students;
    }

    public boolean updateStudent(
            int id,
            String name,
            String gender,
            String address,
            String contact,
            String email,
            String faculty,
            String semester
    ) throws SQLException {

        String sql = "UPDATE students SET "
                + "name = ?, gender = ?, address = ?, "
                + "contact = ?, email = ?, faculty = ?, "
                + "semester = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, gender);
            ps.setString(3, address);
            ps.setString(4, contact);
            ps.setString(5, email);
            ps.setString(6, faculty);
            ps.setString(7, semester);
            ps.setInt(8, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int id) throws SQLException {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    public List<Object[]> searchStudents(String keyword)
            throws SQLException {

        List<Object[]> students = new ArrayList<>();

        String sql = "SELECT * FROM students "
                + "WHERE CAST(id AS CHAR) LIKE ? "
                + "OR name LIKE ? ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String searchValue = "%" + keyword + "%";

            ps.setString(1, searchValue);
            ps.setString(2, searchValue);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Object[] student = {
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getString("contact"),
                        rs.getString("email"),
                        rs.getString("faculty"),
                        rs.getString("semester")
                    };

                    students.add(student);
                }
            }
        }

        return students;
    }
}
