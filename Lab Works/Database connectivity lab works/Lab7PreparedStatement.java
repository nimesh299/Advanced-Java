package advancedjavalab;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Lab7PreparedStatement {

    static void insert(String[] values) throws SQLException {
        String sql = "INSERT INTO students "
                + "(name, address, contact, faculty, level_name, email) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                ps.setString(i + 1, values[i]);
            }
            ps.executeUpdate();
        }
    }

    static List<Object[]> findAll() throws SQLException {
        String sql = "SELECT * FROM students ORDER BY id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return toRows(rs);
        }
    }

    static List<Object[]> toRows(ResultSet rs) throws SQLException {
        List<Object[]> rows = new ArrayList<>();

        while (rs.next()) {
            rows.add(new Object[] {
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("address"),
                rs.getString("contact"),
                rs.getString("faculty"),
                rs.getString("level_name"),
                rs.getString("email")
            });
        }
        return rows;
    }

    public static void main(String[] args) {
        Lab5Registration.main(args);
    }
}