package edu.univ.erp.data;
import edu.univ.erp.auth.UserAuth;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.*;

/**
 * Handles authentication-related database operations.
 * This file replaces old LoginDAO + old UserAuthDAO.
 */
public class UserAuthDAO {

    /**
     * Login using username + raw password.
     * Returns UserAuth if successful, else null.
     */
    public UserAuth login(String username, String password) {

        String sql = """
            SELECT user_id, username, password_hash, role
            FROM auth_db.users_auth
            WHERE username = ?
        """;

        try (Connection conn = DBConnection.getAuthDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) {
                return null;  // Username not found
            }

            String storedHash = rs.getString("password_hash");

            // Verify password using BCrypt
            if (!BCrypt.checkpw(password, storedHash)) {
                return null;  // Wrong password
            }

            // Build authenticated user object
            UserAuth user = new UserAuth();
            user.setUserId(rs.getInt("user_id"));
            user.setUsername(rs.getString("username"));
            user.setRole(rs.getString("role"));

            return user;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Find user by username (used for addUser, validation, etc.)
     */
    public UserAuth findByUsername(String username) {

        String sql = """
            SELECT user_id, username, password_hash, role
            FROM auth_db.users_auth
            WHERE username = ?
        """;

        try (Connection conn = DBConnection.getAuthDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) return null;

            UserAuth user = new UserAuth();
            user.setUserId(rs.getInt("user_id"));
            user.setUsername(rs.getString("username"));
            user.setRole(rs.getString("role"));
            user.setPasswordHash(rs.getString("password_hash"));

            return user;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}

