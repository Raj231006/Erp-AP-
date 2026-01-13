package edu.univ.erp.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {

    public boolean markAttendance(int enrollmentId, String date, String status) {

        // 🔥🔥🔥 FIX #2A — Check if attendance for same date already exists
        String checkSql = "SELECT attendance_id FROM attendance WHERE enrollment_id = ? AND date = ?";

        try (Connection conn = DBConnection.getErpDbConnection();
            PreparedStatement check = conn.prepareStatement(checkSql)) {

            check.setInt(1, enrollmentId);
            check.setString(2, date);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                // 🔥🔥🔥 FIX #2B — UPDATE existing row instead of inserting duplicate
                String updateSql = "UPDATE attendance SET status = ? WHERE attendance_id = ?";
                PreparedStatement update = conn.prepareStatement(updateSql);
                update.setString(1, status);
                update.setInt(2, rs.getInt("attendance_id"));
                return update.executeUpdate() > 0;
            }

            // 🔥🔥🔥 FIX #2C — If no row exists, INSERT new one
            String insertSql = "INSERT INTO attendance (enrollment_id, date, status) VALUES (?, ?, ?)";
            PreparedStatement insert = conn.prepareStatement(insertSql);
            insert.setInt(1, enrollmentId);
            insert.setString(2, date);
            insert.setString(3, status);
            return insert.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }



    public List<String[]> getAttendanceForStudent(int studentId) {
        List<String[]> rows = new ArrayList<>();

        String sql = """
            SELECT c.code, c.title, a.date, a.status
            FROM attendance a
            JOIN enrollments e ON a.enrollment_id = e.enrollment_id
            JOIN sections s ON e.section_id = s.section_id
            JOIN courses c ON c.course_id = s.course_id
            WHERE e.student_id = ?
            ORDER BY a.date DESC
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                rows.add(new String[]{
                        rs.getString("code"),
                        rs.getString("title"),
                        rs.getString("date"),
                        rs.getString("status")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows;
    }
}

