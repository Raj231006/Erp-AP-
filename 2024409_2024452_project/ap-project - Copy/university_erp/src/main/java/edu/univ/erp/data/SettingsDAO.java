package edu.univ.erp.data;

import java.sql.*;

public class SettingsDAO {

    public boolean isMaintenanceOn() {
        String sql = "SELECT value FROM settings WHERE name = 'maintenance_mode'";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("value").equalsIgnoreCase("ON");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false; // default OFF
    }

    public boolean setMaintenance(boolean on) {
        String sql = "UPDATE settings SET value = ? WHERE name = 'maintenance_mode'";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, on ? "ON" : "OFF");
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}


