package edu.univ.erp.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TimetableDAO {

    public List<String[]> getStudentSchedule(int studentId) {
        List<String[]> table = new ArrayList<>();

        String sql = """
            SELECT c.code, c.title, s.day_time, s.room, s.semester, s.year
            FROM enrollments e
            JOIN sections s ON e.section_id = s.section_id
            JOIN courses c ON s.course_id = c.course_id
            WHERE e.student_id = ? AND e.status = 'ENROLLED'
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                table.add(new String[]{
                        rs.getString("code"),
                        rs.getString("title"),
                        rs.getString("day_time"),
                        rs.getString("room"),
                        rs.getString("semester"),
                        String.valueOf(rs.getInt("year"))
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return table;
    }
}
