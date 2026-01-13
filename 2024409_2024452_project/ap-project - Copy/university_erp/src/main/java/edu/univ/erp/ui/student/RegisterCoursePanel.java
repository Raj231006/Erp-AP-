// package edu.univ.erp.ui.student;

// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.MaintenanceService;
// import edu.univ.erp.service.StudentService;

// import javax.swing.*;
// import java.awt.*;

// public class RegisterCoursePanel extends JPanel {

//     private final MaintenanceService maintenanceService = new MaintenanceService();
//     private final StudentService studentService = new StudentService();

//     public RegisterCoursePanel() {

//         if (!"STUDENT".equals(SessionManager.getRole())) {
//             JOptionPane.showMessageDialog(null, "Access Denied!", "Unauthorized", JOptionPane.ERROR_MESSAGE);
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied", SwingConstants.CENTER), BorderLayout.CENTER);
//             return;
//         }

//         setLayout(new BorderLayout());

//         JLabel lblSection = new JLabel("Enter Section ID:");
//         JTextField txtSection = new JTextField(10);
//         JButton btnRegister = new JButton("Register");
//         JLabel result = new JLabel("", SwingConstants.CENTER);

//         JPanel form = new JPanel();
//         form.add(lblSection);
//         form.add(txtSection);
//         form.add(btnRegister);

//         add(form, BorderLayout.NORTH);
//         add(result, BorderLayout.SOUTH);

//         btnRegister.addActionListener(e -> {

//             if (maintenanceService.isMaintenanceOn()) {
//                 JOptionPane.showMessageDialog(this,
//                         "System is in Maintenance Mode.\nYou cannot register now.",
//                         "Blocked", JOptionPane.WARNING_MESSAGE);
//                 return;
//             }

//             try {
//                 int studentId = SessionManager.getUserId();
//                 int sectionId = Integer.parseInt(txtSection.getText().trim());

//                 int confirm = JOptionPane.showConfirmDialog(
//                         this,
//                         "Register for Section " + sectionId + "?",
//                         "Confirm", JOptionPane.YES_NO_OPTION);

//                 if (confirm != JOptionPane.YES_OPTION) return;

//                 boolean ok = studentService.register(studentId, sectionId);

//                 if (ok) {
//                     result.setText("Registration successful!");
//                     JOptionPane.showMessageDialog(this, "Registration successful!");
//                 } else {
//                     result.setText("Registration failed (duplicate or full).");
//                     JOptionPane.showMessageDialog(this,
//                             "Registration failed.\nAlready enrolled OR class full.",
//                             "Error", JOptionPane.ERROR_MESSAGE);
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

public class RegisterCoursePanel extends JPanel {

    private final MaintenanceService maintenanceService = new MaintenanceService();
    private final StudentService studentService = new StudentService();

    public RegisterCoursePanel() {

        if (!"STUDENT".equals(SessionManager.getRole())) {
            JOptionPane.showMessageDialog(null, "Access Denied!", "Unauthorized", JOptionPane.ERROR_MESSAGE);
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied", SwingConstants.CENTER), BorderLayout.CENTER);
            return;
        }

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("Register for a Course", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(header, BorderLayout.NORTH);

        // ===== CARD WRAPPER =====
        JPanel card = new JPanel();
        card.setLayout(new GridBagLayout());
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

        JButton btnRegister = new JButton("Register");
        btnRegister.setBackground(new Color(33, 150, 243));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnRegister.setFocusPainted(false);
        btnRegister.setPreferredSize(new Dimension(140, 35));

        JLabel result = new JLabel("", SwingConstants.CENTER);
        result.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Layout  
        gbc.gridx = 0; gbc.gridy = 0;
        form.add(lblSection, gbc);

        gbc.gridx = 1; 
        form.add(txtSection, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        form.add(btnRegister, gbc);

        gbc.gridy = 2;
        form.add(result, gbc);

        card.add(form);

        // ===== ACTION =====
        btnRegister.addActionListener(e -> {

            if (maintenanceService.isMaintenanceOn()) {
                JOptionPane.showMessageDialog(this,
                        "System is in Maintenance Mode.\nYou cannot register now.",
                        "Blocked", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int studentId = SessionManager.getUserId();
                int sectionId = Integer.parseInt(txtSection.getText().trim());

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Register for Section " + sectionId + "?",
                        "Confirm", JOptionPane.YES_NO_OPTION);

                if (confirm != JOptionPane.YES_OPTION) return;

                boolean ok = studentService.register(studentId, sectionId);

                if (ok) {
                    result.setText("✔ Registration successful!");
                    result.setForeground(new Color(0, 128, 0));
                } else {
                    result.setText("✖ Registration failed (duplicate or full).");
                    result.setForeground(Color.RED);
                }

            } catch (Exception ex) {
                result.setText("Invalid Section ID!");
                result.setForeground(Color.RED);
            }
        });
    }
}
