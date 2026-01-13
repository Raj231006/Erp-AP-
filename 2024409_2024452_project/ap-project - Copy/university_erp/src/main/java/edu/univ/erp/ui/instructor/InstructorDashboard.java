// package edu.univ.erp.ui.instructor;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.InstructorService;
// import edu.univ.erp.service.MaintenanceService;

// import javax.swing.*;
// import java.awt.*;

// public class InstructorDashboard extends JFrame {

//     private final InstructorService instructorService = new InstructorService();

//     public InstructorDashboard() {

//         // === ROLE CHECK ===
//         if (!AccessControl.requireRole("INSTRUCTOR")) {
//             dispose();
//             return;
//         }

//         setTitle("Instructor Dashboard");
//         setSize(800, 550);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);

//         // --------------------------------------------------
//         // Header
//         // --------------------------------------------------
//         JPanel header = new JPanel(new BorderLayout());
//         header.setBackground(new Color(230, 230, 250));

//         JLabel lblUser = new JLabel(
//                 "Logged in as: " + SessionManager.getUsername() + " (Instructor)",
//                 SwingConstants.LEFT
//         );
//         lblUser.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

//         JButton btnLogout = new JButton("Logout");
//         btnLogout.addActionListener(e -> {
//             SessionManager.clear();
//             dispose();
//             new edu.univ.erp.ui.auth.LoginFrame().setVisible(true);
//         });

//         header.add(lblUser, BorderLayout.WEST);
//         header.add(btnLogout, BorderLayout.EAST);
//         add(header, BorderLayout.NORTH);

//         // --------------------------------------------------
//         // Maintenance banner (read-only info)
//         // --------------------------------------------------
//         MaintenanceService ms = new MaintenanceService();
//         if (ms.isMaintenanceOn()) {
//             JLabel banner = new JLabel(
//                     "⚠ Maintenance Mode is ON — System is in READ-ONLY mode",
//                     SwingConstants.CENTER
//             );
//             banner.setOpaque(true);
//             banner.setBackground(new Color(255, 220, 220));
//             banner.setForeground(Color.RED);
//             banner.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
//             add(banner, BorderLayout.SOUTH);
//         }

//         // --------------------------------------------------
//         // Main buttons
//         // --------------------------------------------------
//         JButton btnMySections    = new JButton("My Sections");
//         JButton btnEnterGrades   = new JButton("Enter Grades");
//         JButton btnComputeFinal  = new JButton("Compute Final Grades");
//         JButton btnAttendance    = new JButton("Record Attendance");
//         JButton btnStats         = new JButton("Class Statistics");
//         JButton btnExportGrades  = new JButton("Export Grades (CSV)");

//         JPanel panel = new JPanel(new GridLayout(6, 1, 5, 5));
//         panel.add(btnMySections);
//         panel.add(btnEnterGrades);
//         panel.add(btnComputeFinal);
//         panel.add(btnAttendance);
//         panel.add(btnStats);
//         panel.add(btnExportGrades);

//         add(panel, BorderLayout.CENTER);

//         // --------------------------------------------------
//         // Button actions
//         // --------------------------------------------------

//         // My Sections
//         btnMySections.addActionListener(e -> {
//             JFrame f = new JFrame("My Sections");
//             f.setSize(800, 400);
//             f.add(new MySectionsPanel());
//             f.setLocationRelativeTo(null);
//             f.setVisible(true);
//         });

//         // Enter Grades
//         btnEnterGrades.addActionListener(e -> {
//             JFrame f = new JFrame("Enter Grades");
//             f.setSize(800, 500);
//             f.add(new GradeEntryPanel());
//             f.setLocationRelativeTo(null);
//             f.setVisible(true);
//         });

//         // Compute Final Grades
//         btnComputeFinal.addActionListener(e -> {
//             JFrame f = new JFrame("Compute Final Grades");
//             f.setSize(600, 350);
//             f.add(new ComputeFinalGradesPanel());
//             f.setLocationRelativeTo(null);
//             f.setVisible(true);
//         });

//         // Record Attendance
//         btnAttendance.addActionListener(e -> {
//             JFrame f = new JFrame("Record Attendance");
//             f.setSize(800, 500);
//             f.add(new AttendancePanel());
//             f.setLocationRelativeTo(null);
//             f.setVisible(true);
//         });

//         // Class Statistics
//         btnStats.addActionListener(e -> {
//             JFrame f = new JFrame("Class Statistics");
//             f.setSize(500, 400);
//             f.add(new ClassStatsPanel());
//             f.setLocationRelativeTo(null);
//             f.setVisible(true);
//         });

//         // Export Grades → CSV
//         btnExportGrades.addActionListener(e -> {
//             String input = JOptionPane.showInputDialog(
//                     this,
//                     "Enter Section ID to export grades:",
//                     "Export Grades (CSV)",
//                     JOptionPane.QUESTION_MESSAGE
//             );

//             if (input == null || input.isBlank()) {
//                 return; // user cancelled
//             }

//             try {
//                 int sectionId = Integer.parseInt(input.trim());
//                 boolean ok = instructorService.exportSectionGradesToCsv(this, sectionId);

//                 if (ok) {
//                     JOptionPane.showMessageDialog(
//                             this,
//                             "Grades exported successfully!",
//                             "Export Complete",
//                             JOptionPane.INFORMATION_MESSAGE
//                     );
//                 }
//             } catch (NumberFormatException ex) {
//                 JOptionPane.showMessageDialog(
//                         this,
//                         "Invalid section ID.",
//                         "Error",
//                         JOptionPane.ERROR_MESSAGE
//                 );
//             }
//         });
//     }
// }

package edu.univ.erp.ui.instructor;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.InstructorService;
import edu.univ.erp.service.MaintenanceService;

import javax.swing.*;
import java.awt.*;

public class InstructorDashboard extends JFrame {

    private final InstructorService instructorService = new InstructorService();

    public InstructorDashboard() {

        if (!AccessControl.requireRole("INSTRUCTOR")) {
            dispose();
            return;
        }

        setTitle("Instructor Dashboard");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // ============================================================
        // TITLE
        // ============================================================
        JLabel title = new JLabel("Instructor Dashboard", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        // ============================================================
        // WELCOME TEXT
        // ============================================================
        JLabel lblUser = new JLabel(
                "Welcome, " + SessionManager.getUsername() + "  |  Role: INSTRUCTOR",
                SwingConstants.CENTER
        );

        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblUser.setBorder(BorderFactory.createEmptyBorder(5, 0, 20, 0));

        add(lblUser, BorderLayout.BEFORE_FIRST_LINE);

        // ============================================================
        // Maintenance Banner
        // ============================================================
        MaintenanceService ms = new MaintenanceService();
        if (ms.isMaintenanceOn()) {
            JLabel banner = new JLabel(
                    "⚠ Maintenance Mode is ON — System is READ-ONLY",
                    SwingConstants.CENTER
            );
            banner.setOpaque(true);
            banner.setBackground(new Color(255, 220, 220));
            banner.setForeground(Color.RED);
            banner.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            add(banner, BorderLayout.AFTER_LAST_LINE);
        }

        // ============================================================
        // Buttons
        // ============================================================
        JButton btnMySections   = styledButton("My Sections");
        JButton btnEnterGrades  = styledButton("Enter Grades");
        JButton btnComputeFinal = styledButton("Compute Final Grades");
        JButton btnAttendance   = styledButton("Record Attendance");
        JButton btnStats        = styledButton("Class Statistics");
        JButton btnExport       = styledButton("Export Grades (CSV)");

        JPanel panel = new JPanel(new GridLayout(6, 1, 12, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        panel.add(btnMySections);
        panel.add(btnEnterGrades);
        panel.add(btnComputeFinal);
        panel.add(btnAttendance);
        panel.add(btnStats);
        panel.add(btnExport);

        add(panel, BorderLayout.CENTER);

        // ============================================================
        // Logout Bar
        // ============================================================
        JButton logout = new JButton("Logout");
        logout.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logout.setForeground(Color.WHITE);
        logout.setBackground(new Color(220, 20, 60));
        logout.setFocusPainted(false);
        logout.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));

        logout.addActionListener(e -> {
            SessionManager.clear();
            dispose();
            new edu.univ.erp.ui.auth.LoginFrame().setVisible(true);
        });

        add(logout, BorderLayout.SOUTH);

        // ============================================================
        // Actions (logic unchanged)
        // ============================================================
        btnMySections.addActionListener(e -> open("My Sections", new MySectionsPanel()));
        btnEnterGrades.addActionListener(e -> open("Enter Grades", new GradeEntryPanel()));
        btnComputeFinal.addActionListener(e -> open("Compute Final Grades", new ComputeFinalGradesPanel()));
        btnAttendance.addActionListener(e -> open("Record Attendance", new AttendancePanel()));
        btnStats.addActionListener(e -> open("Class Statistics", new ClassStatsPanel()));

        btnExport.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter Section ID:");
            if (input == null || input.isBlank()) return;

            try {
                int id = Integer.parseInt(input.trim());
                boolean ok = instructorService.exportSectionGradesToCsv(this, id);

                JOptionPane.showMessageDialog(
                        this,
                        ok ? "Grades exported successfully!" : "Export failed."
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid ID!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }

    private JButton styledButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        b.setBackground(new Color(245, 245, 245));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(12, 10, 12, 10)
        ));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void open(String title, JPanel panel) {
        JFrame f = new JFrame(title);
        f.setSize(700, 450);
        f.setLocationRelativeTo(null);
        f.add(panel);
        f.setVisible(true);
    }
}
