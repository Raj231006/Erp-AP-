// package edu.univ.erp.ui.student;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.StudentService;
// import edu.univ.erp.util.PDFTranscriptExporter;

// import javax.swing.*;
// import java.awt.*;
// import java.text.DecimalFormat;

// public class StudentDashboard extends JFrame {

//     private final StudentService studentService = new StudentService();
//     private JLabel lblGPA;

//     public StudentDashboard() {

//         AccessControl.requireRole("STUDENT");

//         setTitle("Student Dashboard");
//         setSize(700, 520);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);

//         String username = SessionManager.getUsername();
//         int studentId = SessionManager.getUserId();

//         JPanel header = new JPanel(new BorderLayout());
//         header.setBackground(new Color(230, 230, 250));

//         JLabel lblUser = new JLabel("Logged in as: " + username + " (Student)", SwingConstants.LEFT);
//         lblUser.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

//         lblGPA = new JLabel(getGpaText(studentId), SwingConstants.CENTER);

//         JButton btnGPA = new JButton("Refresh GPA");
//         btnGPA.addActionListener(e -> lblGPA.setText(getGpaText(studentId)));

//         JPanel gpaPanel = new JPanel();
//         gpaPanel.add(lblGPA);
//         gpaPanel.add(btnGPA);

//         JButton btnLogout = new JButton("Logout");
//         btnLogout.addActionListener(e -> {
//             SessionManager.clear();
//             dispose();
//             new edu.univ.erp.ui.auth.LoginFrame().setVisible(true);
//         });

//         header.add(lblUser, BorderLayout.WEST);
//         header.add(gpaPanel, BorderLayout.CENTER);
//         header.add(btnLogout, BorderLayout.EAST);
//         add(header, BorderLayout.NORTH);

//         // === Main Menu Buttons ===
//         JButton btnCatalog = new JButton("Browse Course Catalog");
//         JButton btnRegister = new JButton("Register for Course");
//         JButton btnDrop = new JButton("Drop Course");
//         JButton btnTimetable = new JButton("View Timetable");
//         JButton btnGrades = new JButton("View Grades");
//         JButton btnAttendance = new JButton("View Attendance");
//         JButton btnTranscript = new JButton("Download Transcript (PDF)");

//         JPanel panel = new JPanel(new GridLayout(7, 1, 5, 5));
//         panel.add(btnCatalog);
//         panel.add(btnRegister);
//         panel.add(btnDrop);
//         panel.add(btnTimetable);
//         panel.add(btnGrades);
//         panel.add(btnAttendance);
//         panel.add(btnTranscript);

//         add(panel, BorderLayout.CENTER);

//         btnCatalog.addActionListener(e -> show("Course Catalog", new CourseCatalogPanel()));
//         btnRegister.addActionListener(e -> show("Register Course", new RegisterCoursePanel()));
//         btnDrop.addActionListener(e -> show("Drop Course", new DropCoursePanel()));
//         btnTimetable.addActionListener(e -> show("My Timetable", new TimetablePanel()));
//         btnGrades.addActionListener(e -> show("My Grades", new GradesPanel()));
//         btnAttendance.addActionListener(e -> show("My Attendance", new AttendanceViewPanel()));

//         btnTranscript.addActionListener(e -> {
//             boolean ok = PDFTranscriptExporter.exportTranscript(studentId, username);
//             JOptionPane.showMessageDialog(this,
//                     ok ? "Transcript downloaded!" : "Failed to export transcript!");
//         });
//     }

//     private void show(String title, JPanel panel) {
//         JFrame f = new JFrame(title);
//         f.setSize(600, 400);
//         f.setLocationRelativeTo(null);
//         f.add(panel);
//         f.setVisible(true);
//     }

//     /** GPA: Numeric + Letter */
//     private String getGpaText(int studentId) {
//         double gpa = studentService.computeGPA(studentId);
//         if (gpa < 0) return "GPA: N/A";

//         return "GPA: " + new DecimalFormat("#0.00").format(gpa);
//     }
// }

package edu.univ.erp.ui.student;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.StudentService;
import edu.univ.erp.util.PDFTranscriptExporter;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class StudentDashboard extends JFrame {

    private final StudentService studentService = new StudentService();
    private JLabel lblGPA;

    public StudentDashboard() {

        AccessControl.requireRole("STUDENT");

        setTitle("Student Dashboard");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        String username = SessionManager.getUsername();
        int studentId = SessionManager.getUserId();

        // ============================================================
        // TITLE
        // ============================================================
        JLabel title = new JLabel("Student Dashboard", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        // ============================================================
        // GPA + Welcome
        // ============================================================
        lblGPA = new JLabel(getGpaText(studentId), SwingConstants.CENTER);
        lblGPA.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnGPA = styledButton("Refresh GPA");
        btnGPA.addActionListener(e -> lblGPA.setText(getGpaText(studentId)));

        JLabel welcome = new JLabel(
                "Welcome, " + username + "  |  Role: STUDENT",
                SwingConstants.CENTER
        );
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcome.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        JPanel topInfo = new JPanel(new GridLayout(3, 1));
        topInfo.setBackground(Color.WHITE);
        topInfo.add(welcome);
        topInfo.add(lblGPA);
        topInfo.add(btnGPA);

        add(topInfo, BorderLayout.BEFORE_FIRST_LINE);

        // ============================================================
        // Buttons
        // ============================================================
        JButton btnCatalog      = styledButton("Browse Course Catalog");
        JButton btnRegister     = styledButton("Register for Course");
        JButton btnDrop         = styledButton("Drop Course");
        JButton btnTimetable    = styledButton("View Timetable");
        JButton btnGrades       = styledButton("View Grades");
        JButton btnAttendance   = styledButton("View Attendance");
        JButton btnTranscript   = styledButton("Download Transcript (PDF)");

        JPanel panel = new JPanel(new GridLayout(7, 1, 12, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        panel.add(btnCatalog);
        panel.add(btnRegister);
        panel.add(btnDrop);
        panel.add(btnTimetable);
        panel.add(btnGrades);
        panel.add(btnAttendance);
        panel.add(btnTranscript);

        add(panel, BorderLayout.CENTER);

        // ============================================================
        // LOGOUT BAR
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
        // Button Actions
        // ============================================================
        btnCatalog.addActionListener(e -> show("Course Catalog", new CourseCatalogPanel()));
        btnRegister.addActionListener(e -> show("Register Course", new RegisterCoursePanel()));
        btnDrop.addActionListener(e -> show("Drop Course", new DropCoursePanel()));
        btnTimetable.addActionListener(e -> show("My Timetable", new TimetablePanel()));
        btnGrades.addActionListener(e -> show("My Grades", new GradesPanel()));
        btnAttendance.addActionListener(e -> show("My Attendance", new AttendanceViewPanel()));

        btnTranscript.addActionListener(e -> {
            boolean ok = PDFTranscriptExporter.exportTranscript(studentId, username);
            JOptionPane.showMessageDialog(
                    this,
                    ok ? "Transcript downloaded!" : "Failed to export transcript!"
            );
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

    private void show(String title, JPanel panel) {
        JFrame f = new JFrame(title);
        f.setSize(600, 400);
        f.setLocationRelativeTo(null);
        f.add(panel);
        f.setVisible(true);
    }

    private String getGpaText(int studentId) {
        double gpa = studentService.computeGPA(studentId);
        if (gpa < 0) return "GPA: N/A";
        return "GPA: " + new DecimalFormat("#0.00").format(gpa);
    }
}
