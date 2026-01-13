// package edu.univ.erp.ui.admin;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.service.AdminService;

// import javax.swing.*;
// import java.awt.*;

// public class AddCoursePanel extends JPanel {

//     private final AdminService service = new AdminService();

//     public AddCoursePanel() {

//         AccessControl.requireRole("ADMIN");
//         setLayout(new GridLayout(4, 2, 10, 10));

//         JTextField txtCode = new JTextField();
//         JTextField txtTitle = new JTextField();
//         JTextField txtCredits = new JTextField();

//         JButton btnSave = new JButton("Save");

//         add(new JLabel("Course Code:"));
//         add(txtCode);
//         add(new JLabel("Title:"));
//         add(txtTitle);
//         add(new JLabel("Credits:"));
//         add(txtCredits);
//         add(new JLabel(""));
//         add(btnSave);

//         btnSave.addActionListener(e -> {
//             try {
//                 String code = txtCode.getText().trim();
//                 String title = txtTitle.getText().trim();
//                 int credits = Integer.parseInt(txtCredits.getText().trim());

//                 boolean ok = service.addCourse(code, title, credits);

//                 JOptionPane.showMessageDialog(this,
//                         ok ? "Course Added!" : "Failed to Add Course");

//             } catch (Exception ex) {
//                 JOptionPane.showMessageDialog(this,
//                         "Invalid Input!");
//             }
//         });
//     }
// }

package edu.univ.erp.ui.admin;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.service.AdminService;

import javax.swing.*;
import java.awt.*;

public class AddCoursePanel extends JPanel {

    private final AdminService service = new AdminService();

    public AddCoursePanel() {

        AccessControl.requireRole("ADMIN");
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ---------- TITLE ----------
        JLabel title = new JLabel("Add New Course", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // ---------- FORM PANEL ----------
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblCode = new JLabel("Course Code:");
        JLabel lblTitle = new JLabel("Title:");
        JLabel lblCredits = new JLabel("Credits:");

        lblCode.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblCredits.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextField txtCode = new JTextField(18);
        JTextField txtTitle = new JTextField(18);
        JTextField txtCredits = new JTextField(18);

        // --- Row 1 ---
        gbc.gridx = 0; gbc.gridy = 0;
        form.add(lblCode, gbc);

        gbc.gridx = 1;
        form.add(txtCode, gbc);

        // --- Row 2 ---
        gbc.gridx = 0; gbc.gridy = 1;
        form.add(lblTitle, gbc);

        gbc.gridx = 1;
        form.add(txtTitle, gbc);

        // --- Row 3 ---
        gbc.gridx = 0; gbc.gridy = 2;
        form.add(lblCredits, gbc);

        gbc.gridx = 1;
        form.add(txtCredits, gbc);

        add(form, BorderLayout.CENTER);

        // ---------- SAVE BUTTON ----------
        JButton btnSave = new JButton("Save");
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnSave.setBackground(new Color(33, 150, 243));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnSave.setPreferredSize(new Dimension(150, 45));

        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        bottom.add(btnSave);
        bottom.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        add(bottom, BorderLayout.SOUTH);

        // ---------- ACTION ----------
        btnSave.addActionListener(e -> {
            try {
                String code = txtCode.getText().trim();
                String titleText = txtTitle.getText().trim();
                int credits = Integer.parseInt(txtCredits.getText().trim());

                if (code.isEmpty() || titleText.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields are required!");
                    return;
                }

                boolean ok = service.addCourse(code, titleText, credits);

                JOptionPane.showMessageDialog(this,
                        ok ? "Course added successfully!" : "Failed to add course");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid input. Please check values!");
            }
        });
    }
}
