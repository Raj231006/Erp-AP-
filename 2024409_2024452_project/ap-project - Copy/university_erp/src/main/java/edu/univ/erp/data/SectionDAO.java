// package edu.univ.erp.data;

// import java.sql.*;
// import java.util.ArrayList;
// import java.util.List;

// public class SectionDAO {

//     // ============================================================
//     // 1. Add Section 
//     // ============================================================
//     public boolean addSection(int courseId,
//                               int instructorId,
//                               String dayTime,
//                               String room,
//                               int capacity,
//                               String semester,
//                               int year,
//                               String dropDeadline) {

//         String sql = """
//             INSERT INTO sections 
//             (course_id, instructor_id, day_time, room, capacity, semester, year, drop_deadline)
//             VALUES (?, ?, ?, ?, ?, ?, ?, ?)
//         """;

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setInt(1, courseId);
//             stmt.setInt(2, instructorId);
//             stmt.setString(3, dayTime);
//             stmt.setString(4, room);
//             stmt.setInt(5, capacity);
//             stmt.setString(6, semester);
//             stmt.setInt(7, year);
//             stmt.setString(8, dropDeadline);

//             return stmt.executeUpdate() > 0;

//         } catch (SQLException e) {
//             e.printStackTrace();
//             return false;
//         }
//     }

//     // ============================================================
//     // 2. Admin list — fetch all section fields
//     // ============================================================
//     public List<String[]> getAdminSectionList() {
//         List<String[]> list = new ArrayList<>();

//         String sql = """
//             SELECT s.section_id, c.code, s.instructor_id, 
//                    s.day_time, s.room, s.capacity,
//                    s.semester, s.year, s.drop_deadline
//             FROM sections s
//             JOIN courses c ON s.course_id = c.course_id
//         """;

//         try (Connection conn = DBConnection.getErpDbConnection();
//              Statement stmt = conn.createStatement();
//              ResultSet rs = stmt.executeQuery(sql)) {

//             while (rs.next()) {
//                 list.add(new String[]{
//                         String.valueOf(rs.getInt("section_id")),
//                         rs.getString("code"),
//                         rs.getString("instructor_id"),
//                         rs.getString("day_time"),
//                         rs.getString("room"),
//                         rs.getString("capacity"),
//                         rs.getString("semester"),
//                         String.valueOf(rs.getInt("year")),
//                         rs.getString("drop_deadline")
//                 });
//             }
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }

//         return list;
//     }

//     // ============================================================
//     // 3. Instructor's sections
//     // ============================================================
//     public List<String[]> getSectionsForInstructor(int instructorId) {
//         List<String[]> data = new ArrayList<>();

//         String sql = """
//             SELECT s.section_id, c.code, c.title
//             FROM sections s
//             JOIN courses c ON s.course_id = c.course_id
//             WHERE instructor_id = ?
//         """;

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setInt(1, instructorId);
//             ResultSet rs = stmt.executeQuery();

//             while (rs.next()) {
//                 data.add(new String[]{
//                         rs.getString("section_id"),
//                         rs.getString("code"),
//                         rs.getString("title")
//                 });
//             }
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }

//         return data;
//     }

//     // ============================================================
//     // 4. Assign Instructor
//     // ============================================================
//     public boolean assignInstructor(int sectionId, int instructorId) {
//         String sql = "UPDATE sections SET instructor_id = ? WHERE section_id = ?";

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setInt(1, instructorId);
//             stmt.setInt(2, sectionId);

//             return stmt.executeUpdate() > 0;

//         } catch (SQLException e) {
//             e.printStackTrace();
//             return false;
//         }
//     }

//     // ============================================================
//     // 5. Update Drop Deadline
//     // ============================================================
//     public boolean updateDropDeadline(int sectionId, String deadline) {
//         String sql = "UPDATE sections SET drop_deadline = ? WHERE section_id = ?";

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setString(1, deadline);
//             stmt.setInt(2, sectionId);

//             return stmt.executeUpdate() > 0;

//         } catch (SQLException e) {
//             e.printStackTrace();
//             return false;
//         }
//     }
// }

package edu.univ.erp.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SectionDAO {

    // ============================================================
    // 1. Add Section 
    // ============================================================
    public boolean addSection(int courseId,
                              int instructorId,
                              String dayTime,
                              String room,
                              int capacity,
                              String semester,
                              int year,
                              String dropDeadline) {

        String sql = """
            INSERT INTO sections 
            (course_id, instructor_id, day_time, room, capacity, semester, year, drop_deadline)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, courseId);
            stmt.setInt(2, instructorId);
            stmt.setString(3, dayTime);
            stmt.setString(4, room);
            stmt.setInt(5, capacity);
            stmt.setString(6, semester);
            stmt.setInt(7, year);
            stmt.setString(8, dropDeadline);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ============================================================
    // 2. Admin list — fetch all section fields
    // ============================================================
    public List<String[]> getAdminSectionList() {
        List<String[]> list = new ArrayList<>();

        String sql = """
            SELECT s.section_id, c.code, s.instructor_id, 
                   s.day_time, s.room, s.capacity,
                   s.semester, s.year, s.drop_deadline
            FROM sections s
            JOIN courses c ON s.course_id = c.course_id
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new String[]{
                        String.valueOf(rs.getInt("section_id")),
                        rs.getString("code"),
                        rs.getString("instructor_id"),
                        rs.getString("day_time"),
                        rs.getString("room"),
                        rs.getString("capacity"),
                        rs.getString("semester"),
                        String.valueOf(rs.getInt("year")),
                        rs.getString("drop_deadline")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ============================================================
    // 3. Instructor's sections (FIXED!) 
    // ============================================================
    public List<String[]> getSectionsForInstructor(int instructorId) {
        List<String[]> data = new ArrayList<>();

        String sql = """
            SELECT s.section_id, c.code, c.title,
                   s.day_time, s.room, s.semester, s.year
            FROM sections s
            JOIN courses c ON s.course_id = c.course_id
            WHERE s.instructor_id = ?
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, instructorId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                data.add(new String[]{
                        rs.getString("section_id"),
                        rs.getString("code"),
                        rs.getString("title"),
                        rs.getString("day_time"),
                        rs.getString("room"),
                        rs.getString("semester"),
                        rs.getString("year")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return data;
    }

    // ============================================================
    // 4. Assign Instructor
    // ============================================================
    public boolean assignInstructor(int sectionId, int instructorId) {
        String sql = "UPDATE sections SET instructor_id = ? WHERE section_id = ?";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, instructorId);
            stmt.setInt(2, sectionId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ============================================================
    // 5. Update Drop Deadline
    // ============================================================
    public boolean updateDropDeadline(int sectionId, String deadline) {
        String sql = "UPDATE sections SET drop_deadline = ? WHERE section_id = ?";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, deadline);
            stmt.setInt(2, sectionId);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
