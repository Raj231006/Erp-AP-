package edu.univ.erp.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TranscriptDAO {

    public List<String[]> getTranscript(int studentId) {
        List<String[]> data = new ArrayList<>();

        String sql = """
            SELECT c.code, c.title, g.final_grade, s.semester, s.year
            FROM grades g
            JOIN enrollments e ON g.enrollment_id = e.enrollment_id
            JOIN sections s ON e.section_id = s.section_id
            JOIN courses c ON s.course_id = c.course_id
            WHERE e.student_id = ?
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                data.add(new String[]{
                        rs.getString("code"),
                        rs.getString("title"),
                        rs.getString("final_grade"),
                        rs.getString("semester"),
                        String.valueOf(rs.getInt("year"))
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return data;
    }
}

