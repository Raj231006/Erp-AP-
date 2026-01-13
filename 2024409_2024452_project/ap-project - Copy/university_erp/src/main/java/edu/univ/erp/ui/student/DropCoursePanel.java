// package edu.univ.erp.ui.student;

// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.MaintenanceService;
// import edu.univ.erp.service.StudentService;

// import javax.swing.*;
// import java.awt.*;

// public class DropCoursePanel extends JPanel {

//     private final MaintenanceService maintenanceService = new MaintenanceService();
//     private final StudentService studentService = new StudentService();

//     public DropCoursePanel() {

//         if (!"STUDENT".equals(SessionManager.getRole())) {
//             JOptionPane.showMessageDialog(null,
//                     "Only students can drop courses.",
//                     "Unauthorized",
//                     JOptionPane.ERROR_MESSAGE);
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied", SwingConstants.CENTER), BorderLayout.CENTER);
//             return;
//         }

//         setLayout(new BorderLayout());

//         JLabel lblSection = new JLabel("Enter Section ID to Drop:");
//         JTextField txtSection = new JTextField(10);
//         JButton btnDrop = new JButton("Drop Course");
//         JLabel result = new JLabel("", SwingConstants.CENTER);

//         JPanel form = new JPanel();
//         form.add(lblSection);
//         form.add(txtSection);
//         form.add(btnDrop);

//         add(form, BorderLayout.NORTH);
//         add(result, BorderLayout.SOUTH);

//         btnDrop.addActionListener(e -> {

//             if (maintenanceService.isMaintenanceOn()) {
//                 JOptionPane.showMessageDialog(
//                         this,
//                         "System is in Maintenance Mode.\nYou cannot drop now.",
//                         "Blocked",
//                         JOptionPane.WARNING_MESSAGE
//                 );
//                 return;
//             }

//             try {
//                 int studentId = SessionManager.getUserId();
//                 int sectionId = Integer.parseInt(txtSection.getText().trim());

//                 // Validate drop rules
//                 String validation = studentService.canDrop(studentId, sectionId);

//                 if (!validation.equals("OK")) {
//                     JOptionPane.showMessageDialog(this, validation, "Cannot Drop", JOptionPane.WARNING_MESSAGE);
//                     result.setText(validation);
//                     return;
//                 }

//                 int confirm = JOptionPane.showConfirmDialog(
//                         this,
//                         "Drop Section " + sectionId + "?",
//                         "Confirm Drop",
//                         JOptionPane.YES_NO_OPTION
//                 );

//                 if (confirm != JOptionPane.YES_OPTION) return;

//                 boolean ok = studentService.drop(studentId, sectionId);

//                 if (ok) {
//                     result.setText("Course dropped successfully!");
//                     JOptionPane.showMessageDialog(this, "Course dropped successfully!");
//                 } else {
//                     result.setText("Drop failed.");
//                     JOptionPane.showMessageDialog(this, "Drop failed!", "Error", JOptionPane.ERROR_MESSAGE);
//                 }

//             } catch (Exception ex) {
//                 result.setText("Invalid Section ID!");
//             }
//         });
//     }
// }


package edu.univ.erp.ui.student;

import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.MaintenanceService;
import edu.univ.erp.service.StudentService;

import javax.swing.*;
import java.awt.*;

public class DropCoursePanel extends JPanel {

    private final MaintenanceService maintenanceService = new MaintenanceService();
    private final StudentService studentService = new StudentService();

    public DropCoursePanel() {

        if (!"STUDENT".equals(SessionManager.getRole())) {
            JOptionPane.showMessageDialog(null,
                    "Only students can drop courses.",
                    "Unauthorized",
                    JOptionPane.ERROR_MESSAGE);
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied", SwingConstants.CENTER), BorderLayout.CENTER);
            return;
        }

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("Drop a Course", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(header, BorderLayout.NORTH);

        // ===== CARD WRAPPER =====
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        add(card, BorderLayout.CENTER);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblSection = new JLabel("Section ID:");
        lblSection.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextField txtSection = new JTextField(10);
        txtSection.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JButton btnDrop = new JButton("Drop Course");
        btnDrop.setBackground(new Color(244, 67, 54));
        btnDrop.setForeground(Color.WHITE);
        btnDrop.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnDrop.setFocusPainted(false);
        btnDrop.setPreferredSize(new Dimension(150, 35));

        JLabel result = new JLabel("", SwingConstants.CENTER);
        result.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Layout
        gbc.gridx = 0; gbc.gridy = 0;
        form.add(lblSection, gbc);

        gbc.gridx = 1;
        form.add(txtSection, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        form.add(btnDrop, gbc);

        gbc.gridy = 2;
        form.add(result, gbc);

        card.add(form);

        // ===== ACTION =====
        btnDrop.addActionListener(e -> {

            if (maintenanceService.isMaintenanceOn()) {
                JOptionPane.showMessageDialog(
                        this,
                        "System is in Maintenance Mode.\nYou cannot drop now.",
                        "Blocked",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            try {
                int studentId = SessionManager.getUserId();
                int sectionId = Integer.parseInt(txtSection.getText().trim());

                String validation = studentService.canDrop(studentId, sectionId);

                if (!validation.equals("OK")) {
                    result.setText(validation);
                    result.setForeground(Color.RED);
                    JOptionPane.showMessageDialog(this, validation, "Cannot Drop", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Drop Section " + sectionId + "?",
                        "Confirm Drop",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm != JOptionPane.YES_OPTION) return;

                boolean ok = studentService.drop(studentId, sectionId);

                if (ok) {
                    result.setText("✔ Course dropped successfully!");
                    result.setForeground(new Color(0, 128, 0));
                } else {
                    result.setText("✖ Drop failed.");
                    result.setForeground(Color.RED);
                }

            } catch (Exception ex) {
                result.setText("Invalid Section ID!");
                result.setForeground(Color.RED);
            }
        });
    }
}





