package edu.univ.erp.data;

import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;

public class UserDAO {

    // ---------------------------------
    // 1) Add User to AUTH DB
    // ---------------------------------
    public int addUser(String username, String passwordPlain, String role) {

        String sql = "INSERT INTO auth_db.users_auth (username, password_hash, role) VALUES (?, ?, ?)";

        String hash = BCrypt.hashpw(passwordPlain, BCrypt.gensalt(10));

        try (Connection conn = DBConnection.getAuthDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, username);
            stmt.setString(2, hash);
            stmt.setString(3, role);

            int rows = stmt.executeUpdate();
            if (rows == 0) return -1;

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int userId = rs.getInt(1);

                // ALSO create ERP row
                createErpEntry(userId, role);

                return userId;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    // ---------------------------------
    // 2) Insert into ERP DB (students/instructors)
    // ---------------------------------
    private void createErpEntry(int userId, String role) {
        try (Connection conn = DBConnection.getErpDbConnection()) {

            String sql;

            switch (role.toUpperCase()) {

                case "STUDENT":
                    sql = "INSERT INTO students (user_id) VALUES (?)";
                    break;

                case "INSTRUCTOR":
                    sql = "INSERT INTO instructors (user_id) VALUES (?)";
                    break;

                default:
                    return; // ADMIN does not need ERP entry
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, userId);
                stmt.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


