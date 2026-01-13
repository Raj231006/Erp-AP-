// package edu.univ.erp.ui.admin;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.auth.SessionManager;

// import javax.swing.*;
// import java.awt.*;

// public class AdminDashboard extends JFrame {

//     public AdminDashboard() {

//         AccessControl.requireRole("ADMIN");

//         setTitle("Admin Dashboard");
//         setSize(600, 650);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);

//         JPanel header = new JPanel(new BorderLayout());
//         JLabel userInfo = new JLabel(
//                 "Logged in as: " + SessionManager.getUsername() +
//                         "   |   Role: " + SessionManager.getRole()
//         );
//         JButton btnLogout = new JButton("Logout");

//         btnLogout.addActionListener(e -> {
//             SessionManager.clear();
//             dispose();
//             new edu.univ.erp.ui.auth.LoginFrame().setVisible(true);
//         });

//         header.add(userInfo, BorderLayout.WEST);
//         header.add(btnLogout, BorderLayout.EAST);
//         add(header, BorderLayout.NORTH);

//         JButton btnAddCourse = new JButton("Add Course");
//         JButton btnAddSection = new JButton("Add Section");
//         JButton btnViewCourses = new JButton("View Course List");
//         JButton btnViewSections = new JButton("View Section List");
//         JButton btnAddUser = new JButton("Add User (Student/Instructor)");
//         JButton btnAssignInstructor = new JButton("Assign Instructor to Section");
//         JButton btnMaintenance = new JButton("Maintenance Mode");
//         JButton btnEditDeadline = new JButton("Edit Section Drop Deadline");

//         JPanel panel = new JPanel(new GridLayout(8, 1, 10, 10));
//         panel.add(btnAddCourse);
//         panel.add(btnAddSection);
//         panel.add(btnViewCourses);
//         panel.add(btnViewSections);
//         panel.add(btnAddUser);
//         panel.add(btnAssignInstructor);
//         panel.add(btnMaintenance);
//         panel.add(btnEditDeadline);

//         add(panel, BorderLayout.CENTER);

//         btnAddCourse.addActionListener(e -> open("Add Course", new AddCoursePanel()));
//         btnAddSection.addActionListener(e -> open("Add Section", new AddSectionPanel()));
//         btnViewCourses.addActionListener(e -> open("Courses", new CourseListPanel()));
//         btnViewSections.addActionListener(e -> open("Sections", new SectionListPanel()));
//         btnAddUser.addActionListener(e -> open("Add User", new AddUserPanel()));
//         btnAssignInstructor.addActionListener(e -> open("Assign Instructor", new AssignInstructorPanel()));
//         btnMaintenance.addActionListener(e -> open("Maintenance", new MaintenancePanel()));
//         btnEditDeadline.addActionListener(e -> open("Edit Drop Deadline", new EditDropDeadlinePanel()));
//     }

//     private void open(String title, JPanel panel) {
//         JFrame frame = new JFrame(title);
//         frame.setSize(600, 450);
//         frame.setLocationRelativeTo(null);
//         frame.add(panel);
//         frame.setVisible(true);
//     }
// }

package edu.univ.erp.ui.admin;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.auth.SessionManager;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {

        AccessControl.requireRole("ADMIN");

        setTitle("Admin Dashboard");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // ---------- TITLE ----------
        JLabel title = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        // ---------- WELCOME MESSAGE ----------
        JLabel welcome = new JLabel(
                "Welcome, " + SessionManager.getUsername() +
                        "  |  Role: " + SessionManager.getRole(),
                SwingConstants.CENTER
        );
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcome.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        // ---------- MAIN BUTTON PANEL ----------
        JPanel panel = new JPanel(new GridLayout(8, 1, 12, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));

        JButton btnAddCourse = styledButton("Add Course");
        JButton btnAddSection = styledButton("Add Section");
        JButton btnViewCourses = styledButton("View Course List");
        JButton btnViewSections = styledButton("View Section List");
        JButton btnAddUser = styledButton("Add User (Student/Instructor)");
        JButton btnAssignInstructor = styledButton("Assign Instructor to Section");
        JButton btnMaintenance = styledButton("Maintenance Mode");
        JButton btnEditDeadline = styledButton("Edit Section Drop Deadline");

        panel.add(btnAddCourse);
        panel.add(btnAddSection);
        panel.add(btnViewCourses);
        panel.add(btnViewSections);
        panel.add(btnAddUser);
        panel.add(btnAssignInstructor);
        panel.add(btnMaintenance);
        panel.add(btnEditDeadline);

        // Center container (welcome + buttons)
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(Color.WHITE);
        center.add(welcome, BorderLayout.NORTH);
        center.add(panel, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        // ---------- LOGOUT BAR ----------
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

        // ---------- ACTIONS ----------
        btnAddCourse.addActionListener(e -> open("Add Course", new AddCoursePanel()));
        btnAddSection.addActionListener(e -> open("Add Section", new AddSectionPanel()));
        btnViewCourses.addActionListener(e -> open("Courses", new CourseListPanel()));
        btnViewSections.addActionListener(e -> open("Sections", new SectionListPanel()));
        btnAddUser.addActionListener(e -> open("Add User", new AddUserPanel()));
        btnAssignInstructor.addActionListener(e -> open("Assign Instructor", new AssignInstructorPanel()));
        btnMaintenance.addActionListener(e -> open("Maintenance", new MaintenancePanel()));
        btnEditDeadline.addActionListener(e -> open("Edit Drop Deadline", new EditDropDeadlinePanel()));
    }

    // ---------- Reusable Styled Button ----------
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

    // ---------- Open child window ----------
    private void open(String title, JPanel panel) {
        JFrame frame = new JFrame(title);
        frame.setSize(600, 450);
        frame.setLocationRelativeTo(null);
        frame.add(panel);
        frame.setVisible(true);
    }
}
