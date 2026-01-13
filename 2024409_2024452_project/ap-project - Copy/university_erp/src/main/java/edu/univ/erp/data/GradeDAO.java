package edu.univ.erp.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GradeDAO {

    /** Save or update score for a specific grade component */
    public boolean saveOrUpdateGrade(int enrollmentId, String component, double score, double weight) {
        String selectSql = "SELECT grade_id FROM grades WHERE enrollment_id = ? AND component = ?";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement check = conn.prepareStatement(selectSql)) {

            check.setInt(1, enrollmentId);
            check.setString(2, component);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                String updateSql =
                        "UPDATE grades SET score = ?, weight = ? WHERE grade_id = ?";
                try (PreparedStatement update = conn.prepareStatement(updateSql)) {
                    update.setDouble(1, score);
                    update.setDouble(2, weight);
                    update.setInt(3, rs.getInt("grade_id"));
                    return update.executeUpdate() > 0;
                }
            } else {
                String insertSql =
                        "INSERT INTO grades (enrollment_id, component, score, weight) VALUES (?, ?, ?, ?)";
                try (PreparedStatement insert = conn.prepareStatement(insertSql)) {
                    insert.setInt(1, enrollmentId);
                    insert.setString(2, component);
                    insert.setDouble(3, score);
                    insert.setDouble(4, weight);
                    return insert.executeUpdate() > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Compute final grade and update DB */
    public void computeFinalGrades(int sectionId) {

        String sql = """
            SELECT e.enrollment_id, g.score, g.weight
            FROM enrollments e
            JOIN grades g ON e.enrollment_id = g.enrollment_id
            WHERE e.section_id = ? AND e.status = 'ENROLLED'
            ORDER BY e.enrollment_id
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, sectionId);
            ResultSet rs = stmt.executeQuery();

            int currentEnrollment = -1;
            double totalWeighted = 0.0;
            double totalWeight = 0.0;

            while (rs.next()) {
                int enrollmentId = rs.getInt("enrollment_id");

                if (currentEnrollment != enrollmentId) {
                    if (currentEnrollment != -1) {
                        updateFinalGrade(currentEnrollment, totalWeighted, totalWeight);
                    }
                    currentEnrollment = enrollmentId;
                    totalWeighted = 0;
                    totalWeight = 0;
                }

                double score = rs.getDouble("score");
                double weight = rs.getDouble("weight");

                totalWeighted += (score * weight);
                totalWeight += weight;
            }

            if (currentEnrollment != -1) {
                updateFinalGrade(currentEnrollment, totalWeighted, totalWeight);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Convert weighted result to letter grade and update DB */
    private void updateFinalGrade(int enrollmentId, double weighted, double weightSum) {

        if (weightSum == 0) return;

        double finalPercent = (weighted / weightSum);

        String letter;
        if (finalPercent >= 85) letter = "A";
        else if (finalPercent >= 70) letter = "B";
        else if (finalPercent >= 55) letter = "C";
        else if (finalPercent >= 40) letter = "D";
        else letter = "F";

        String sql = "UPDATE grades SET final_grade = ? WHERE enrollment_id = ?";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, letter);
            stmt.setInt(2, enrollmentId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /** Final letter grades + course ID returned for Students */
    public List<String[]> getGrades(int studentId) {

        List<String[]> list = new ArrayList<>();

        String sql = """
            SELECT 
                c.code,
                c.title,
                MAX(g.final_grade) AS final_grade,
                c.credits
            FROM enrollments e
            JOIN sections s ON e.section_id = s.section_id
            JOIN courses c ON s.course_id = c.course_id
            JOIN grades g ON g.enrollment_id = e.enrollment_id
            WHERE e.student_id = ?
            AND e.status = 'ENROLLED'
            AND g.final_grade IS NOT NULL
            GROUP BY c.course_id, c.code, c.title, c.credits
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new String[]{
                        rs.getString("code"),
                        rs.getString("title"),
                        rs.getString("final_grade"),
                        String.valueOf(rs.getInt("credits"))
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    
    /** For CSV Export — returns student + all grading rows */
    public List<String[]> getAllGradesForSection(int sectionId) {

        List<String[]> list = new ArrayList<>();

        String sql = """
            SELECT 
                u.user_id,
                u.username,
                g.component,
                g.score,
                g.weight,
                g.final_grade,
                c.credits
            FROM grades g
            JOIN enrollments e ON g.enrollment_id = e.enrollment_id
            JOIN sections s ON e.section_id = s.section_id
            JOIN courses c ON s.course_id = c.course_id
            JOIN auth_db.users_auth u ON e.student_id = u.user_id
            WHERE e.section_id = ?
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, sectionId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new String[]{
                        rs.getInt("user_id") + " - " + rs.getString("username"),
                        rs.getString("component"),
                        rs.getString("score"),
                        rs.getString("weight"),
                        rs.getString("final_grade"),
                        String.valueOf(rs.getInt("credits"))
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }



    /** Used for statistics panel */
    public List<Double> getFinalScores(int sectionId) {
        List<Double> list = new ArrayList<>();

        String sql = """
            SELECT e.enrollment_id,
                SUM(g.score * g.weight) / SUM(g.weight) AS final_numeric
            FROM grades g
            JOIN enrollments e ON g.enrollment_id = e.enrollment_id
            WHERE e.section_id = ? AND e.status = 'ENROLLED'
            GROUP BY e.enrollment_id
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, sectionId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(rs.getDouble("final_numeric"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

}

