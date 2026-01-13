// package edu.univ.erp.data;

// import java.sql.*;
// import java.time.LocalDate;
// import java.util.ArrayList;
// import java.util.List;

// public class EnrollmentDAO {

//     // --- 1: Check already enrolled
//     private boolean isAlreadyEnrolled(int studentId, int sectionId) {
//         String sql = """
//             SELECT enrollment_id
//             FROM enrollments
//             WHERE student_id = ?
//               AND section_id = ?
//               AND status = 'ENROLLED'
//         """;

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setInt(1, studentId);
//             stmt.setInt(2, sectionId);
//             return stmt.executeQuery().next();

//         } catch (SQLException e) {
//             e.printStackTrace();
//             return true;
//         }
//     }

//     // --- 2: Get current enrollment count
//     private int getCurrentEnrollmentCount(int sectionId) {
//         String sql = """
//             SELECT COUNT(*) AS cnt
//             FROM enrollments
//             WHERE section_id = ?
//               AND status = 'ENROLLED'
//         """;

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setInt(1, sectionId);
//             ResultSet rs = stmt.executeQuery();
//             return rs.next() ? rs.getInt("cnt") : 0;

//         } catch (SQLException e) {
//             e.printStackTrace();
//             return 0;
//         }
//     }

//     // --- 3: Section capacity
//     private int getSectionCapacity(int sectionId) {
//         String sql = "SELECT capacity FROM sections WHERE section_id = ?";

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setInt(1, sectionId);
//             ResultSet rs = stmt.executeQuery();
//             return rs.next() ? rs.getInt("capacity") : 0;

//         } catch (SQLException e) {
//             e.printStackTrace();
//             return 0;
//         }
//     }

//     // --- 4: Seat available?
//     private boolean hasSeatAvailable(int sectionId) {
//         return getCurrentEnrollmentCount(sectionId) < getSectionCapacity(sectionId);
//     }

//     // --- 5: PUBLIC METHOD → Register student
//     public boolean register(int studentId, int sectionId) {
//         if (isAlreadyEnrolled(studentId, sectionId)) return false;
//         if (!hasSeatAvailable(sectionId)) return false;

//         String sql = """
//             INSERT INTO enrollments (student_id, section_id, status)
//             VALUES (?, ?, 'ENROLLED')
//         """;

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setInt(1, studentId);
//             stmt.setInt(2, sectionId);
//             return stmt.executeUpdate() > 0;

//         } catch (SQLException e) {
//             e.printStackTrace();
//             return false;
//         }
//     }

//     // --- 6: Get drop deadline
//     private LocalDate getDropDeadline(int sectionId) {
//         String sql = "SELECT drop_deadline FROM sections WHERE section_id = ?";

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setInt(1, sectionId);
//             ResultSet rs = stmt.executeQuery();

//             if (rs.next()) {
//                 Date dbDate = rs.getDate("drop_deadline");
//                 return (dbDate == null) ? null : dbDate.toLocalDate();
//             }

//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//         return null;
//     }

//     // --- 7: PUBLIC METHOD → Can Drop?
//     public String canDrop(int studentId, int sectionId) {
//         if (!isAlreadyEnrolled(studentId, sectionId))
//             return "You are not enrolled in this section.";

//         LocalDate deadline = getDropDeadline(sectionId);
//         if (deadline == null)
//             return "This section has no drop deadline.";

//         if (LocalDate.now().isAfter(deadline))
//             return "Drop deadline has passed!";

//         return "OK";
//     }

//     // --- 8: PUBLIC METHOD → Drop course if OK
//     public boolean drop(int studentId, int sectionId) {
//         String check = canDrop(studentId, sectionId);
//         if (!check.equals("OK")) return false;

//         String sql = """
//             UPDATE enrollments
//             SET status = 'DROPPED'
//             WHERE student_id = ?
//               AND section_id = ?
//         """;

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setInt(1, studentId);
//             stmt.setInt(2, sectionId);
//             return stmt.executeUpdate() > 0;

//         } catch (SQLException e) {
//             e.printStackTrace();
//             return false;
//         }
//     }

//     // --- 9: Students in section for instructor UI
//     public List<String[]> getStudentsInSection(int sectionId) {
//         List<String[]> rows = new ArrayList<>();

//         String sql = """
//             SELECT e.enrollment_id, u.username
//             FROM enrollments e
//             JOIN auth_db.users_auth u ON e.student_id = u.user_id
//             WHERE e.section_id = ?
//               AND e.status = 'ENROLLED'
//         """;

//         try (Connection conn = DBConnection.getErpDbConnection();
//              PreparedStatement stmt = conn.prepareStatement(sql)) {

//             stmt.setInt(1, sectionId);
//             ResultSet rs = stmt.executeQuery();

//             while (rs.next()) {
//                 rows.add(new String[]{
//                         rs.getString("enrollment_id"),
//                         rs.getString("username")
//                 });
//             }
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//         return rows;
//     }
// }

package edu.univ.erp.data;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {

    // --- 1: Check already enrolled (ACTIVE only)
    private boolean isAlreadyEnrolled(int studentId, int sectionId) {
        String sql = """
            SELECT enrollment_id
            FROM enrollments
            WHERE student_id = ?
              AND section_id = ?
              AND status = 'ENROLLED'
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            stmt.setInt(2, sectionId);
            return stmt.executeQuery().next();

        } catch (SQLException e) {
            e.printStackTrace();
            return true;
        }
    }

    // --- ⭐ NEW helper: find if any enrollment exists (even DROPPED)
    private Integer getExistingEnrollmentId(int studentId, int sectionId) {

        String sql = """
            SELECT enrollment_id
            FROM enrollments
            WHERE student_id = ? AND section_id = ?
            LIMIT 1
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            stmt.setInt(2, sectionId);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt("enrollment_id");

        } catch (SQLException e) { e.printStackTrace(); }

        return null;
    }

    // --- 2: Get current enrollment count
    private int getCurrentEnrollmentCount(int sectionId) {
        String sql = """
            SELECT COUNT(*) AS cnt
            FROM enrollments
            WHERE section_id = ?
              AND status = 'ENROLLED'
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, sectionId);
            ResultSet rs = stmt.executeQuery();
            return rs.next() ? rs.getInt("cnt") : 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    // --- 3: Section capacity
    private int getSectionCapacity(int sectionId) {
        String sql = "SELECT capacity FROM sections WHERE section_id = ?";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, sectionId);
            ResultSet rs = stmt.executeQuery();
            return rs.next() ? rs.getInt("capacity") : 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    // --- 4: Seat available?
    private boolean hasSeatAvailable(int sectionId) {
        return getCurrentEnrollmentCount(sectionId) < getSectionCapacity(sectionId);
    }

    // ------------------------------------------------------------------
    // --- 5: FIXED register() — now handles re-register after DROPPED
    // ------------------------------------------------------------------
    public boolean register(int studentId, int sectionId) {

        // ⭐ CASE 1 — already ACTIVE
        if (isAlreadyEnrolled(studentId, sectionId)) return false;

        // ⭐ CASE 2 — no seats
        if (!hasSeatAvailable(sectionId)) return false;

        // ⭐ CASE 3 — student had DROPPED earlier → UPDATE instead of INSERT
        Integer existing = getExistingEnrollmentId(studentId, sectionId);

        if (existing != null) {
            String sql = """
                UPDATE enrollments
                SET status = 'ENROLLED'
                WHERE enrollment_id = ?
            """;

            try (Connection conn = DBConnection.getErpDbConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, existing);
                return stmt.executeUpdate() > 0;

            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }

        // ⭐ CASE 4 — completely new enrollment → INSERT
        String sql = """
            INSERT INTO enrollments (student_id, section_id, status)
            VALUES (?, ?, 'ENROLLED')
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            stmt.setInt(2, sectionId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // --- 6: Get drop deadline
    private LocalDate getDropDeadline(int sectionId) {
        String sql = "SELECT drop_deadline FROM sections WHERE section_id = ?";

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, sectionId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Date dbDate = rs.getDate("drop_deadline");
                return (dbDate == null) ? null : dbDate.toLocalDate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // --- 7: PUBLIC METHOD → Can Drop?
    public String canDrop(int studentId, int sectionId) {
        if (!isAlreadyEnrolled(studentId, sectionId))
            return "You are not enrolled in this section.";

        LocalDate deadline = getDropDeadline(sectionId);
        if (deadline == null)
            return "This section has no drop deadline.";

        if (LocalDate.now().isAfter(deadline))
            return "Drop deadline has passed!";

        return "OK";
    }

    // --- 8: PUBLIC METHOD → Drop course if OK
    public boolean drop(int studentId, int sectionId) {
        String check = canDrop(studentId, sectionId);
        if (!check.equals("OK")) return false;

        String sql = """
            UPDATE enrollments
            SET status = 'DROPPED'
            WHERE student_id = ?
              AND section_id = ?
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, studentId);
            stmt.setInt(2, sectionId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // --- 9: Students in section
    public List<String[]> getStudentsInSection(int sectionId) {
        List<String[]> rows = new ArrayList<>();

        String sql = """
            SELECT e.enrollment_id, u.username
            FROM enrollments e
            JOIN auth_db.users_auth u ON e.student_id = u.user_id
            WHERE e.section_id = ?
              AND e.status = 'ENROLLED'
        """;

        try (Connection conn = DBConnection.getErpDbConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, sectionId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                rows.add(new String[]{
                        rs.getString("enrollment_id"),
                        rs.getString("username")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }
}
