
package telos.dao;

import telos.database.DatabaseConnection;

import java.sql.*;

public class UserDAO {

    // CREATE: Insert a new user
    public void insertUser(String username, String email, String password)
            throws SQLException {

        String sql = """
            INSERT INTO users
            (username, email, password_hash)
            VALUES (?, ?, ?)
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, email);
            pstmt.setString(3, password);

            pstmt.executeUpdate();
        }
    }

    // READ: Display all users
    public void displayUsers() {

        String sql = "SELECT * FROM users";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                System.out.println(rs.getString("username"));
                System.out.println(rs.getString("email"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ: Get the ID of the logged-in user
    public int getUserId(String email, String password) {

        String sql = """
            SELECT user_id FROM users
            WHERE email = ? AND password_hash = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("user_id");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    // READ: Get username using user ID
    public String getUsername(int userId) throws SQLException {

        String sql = """
            SELECT username
            FROM users
            WHERE user_id = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("username");
                }
            }
        }

        return "Explorer";
    }

    // READ: Get total XP using user ID
    public int getTotalXP(int userId) throws SQLException {

        String sql = """
            SELECT total_xp
            FROM users
            WHERE user_id = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total_xp");
                }
            }
        }

        return 0;
    }
}
