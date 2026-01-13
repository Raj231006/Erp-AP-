package edu.univ.erp.data;

import edu.univ.erp.domain.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Course entity.
 * DAO ONLY talks to the database — no business logic.
 * Business logic will be handled in service layer (StudentService/AdminService).
 */
public class CourseDAO {

    // ============================================================
    // 1. Fetch all courses
    // ============================================================
    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();

        String query = "SELECT * FROM courses ORDER BY course_id";

        try (Connection conn = DBConnection.getErpDbConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Course c = new Course();
                c.setCourseId(rs.getInt("course_id"));
                c.setCode(rs.getString("code"));
                c.setTitle(rs.getString("title"));
                c.setCredits(rs.getInt("credits"));
                list.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ============================================================
    // 2. Insert new course
    // ============================================================
    public boolean addCourse(String code, String title, int credits) {

        if (courseExists(code)) {
            return false; // service layer will show message
        }

        String sql = "INSERT INTO courses (code, title, credits) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, code);
            stmt.setString(2, title);
            stmt.setInt(3, credits);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ============================================================
    // 3. Check duplicate course code
    // ============================================================
    public boolean courseExists(String code) {
        String sql = "SELECT course_id FROM courses WHERE code = ?";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, code);
            return stmt.executeQuery().next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ============================================================
    // 4. Delete course (Optional admin privilege)
    // ============================================================
    public boolean deleteCourse(int courseId) {
        String sql = "DELETE FROM courses WHERE course_id = ?";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, courseId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ============================================================
    // 5. Update course details
    // ============================================================
    public boolean updateCourse(int courseId, String code, String title, int credits) {
        String sql = "UPDATE courses SET code = ?, title = ?, credits = ? WHERE course_id = ?";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, code);
            stmt.setString(2, title);
            stmt.setInt(3, credits);
            stmt.setInt(4, courseId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
