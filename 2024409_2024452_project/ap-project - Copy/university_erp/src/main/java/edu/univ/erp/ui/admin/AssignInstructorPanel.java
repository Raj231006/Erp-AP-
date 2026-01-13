// package edu.univ.erp.ui.admin;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.service.AdminService;

// import javax.swing.*;
// import java.awt.*;

// public class AssignInstructorPanel extends JPanel {

//     private final AdminService service = new AdminService();

//     public AssignInstructorPanel() {

//         AccessControl.requireRole("ADMIN");
//         setLayout(new GridLayout(3, 2, 10, 10));

//         JTextField tfSection = new JTextField();
//         JTextField tfInstructor = new JTextField();
//         JButton btnAssign = new JButton("Assign");
//         JLabel status = new JLabel("", SwingConstants.CENTER);

//         add(new JLabel("Section ID:")); add(tfSection);
//         add(new JLabel("Instructor ID:")); add(tfInstructor);
//         add(btnAssign); add(status);

//         btnAssign.addActionListener(e -> {
//             try {
//                 boolean ok = service.assignInstructor(
//                         Integer.parseInt(tfSection.getText()),
//                         Integer.parseInt(tfInstructor.getText())
//                 );

//                 status.setText(ok ? "✔ Assigned!" : "❌ Failed!");

//             } catch (Exception ex) {
//                 status.setText("❌ Invalid input!");
//             }
//         });
//     }
// }


package edu.univ.erp.ui.admin;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.service.AdminService;

import javax.swing.*;
import java.awt.*;

public class AssignInstructorPanel extends JPanel {

    private final AdminService service = new AdminService();

    public AssignInstructorPanel() {

        AccessControl.requireRole("ADMIN");
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("Assign Instructor to Section", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // ===== CARD PANEL =====
        JPanel cardWrapper = new JPanel(new GridBagLayout());
        cardWrapper.setBackground(Color.WHITE);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.anchor = GridBagConstraints.WEST;

        JTextField tfSectionId = new JTextField(15);
        JTextField tfInstructorId = new JTextField(15);

        JLabel lblStatus = new JLabel("", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 16));
        lblStatus.setPreferredSize(new Dimension(280, 30));  

        // == Row 1 : Section ID ==
        gbc.gridx = 0; gbc.gridy = 0;
        card.add(new JLabel("Section ID:"), gbc);

        gbc.gridx = 1;
        card.add(tfSectionId, gbc);

        // == Row 2 : Instructor ID ==
        gbc.gridx = 0; gbc.gridy = 1;
        card.add(new JLabel("Instructor ID:"), gbc);

        gbc.gridx = 1;
        card.add(tfInstructorId, gbc);

        // == Row 3 : Assign Button ==
        JButton btnAssign = new JButton("Assign Instructor");
        btnAssign.setBackground(new Color(33, 150, 243));
        btnAssign.setForeground(Color.WHITE);
        btnAssign.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnAssign.setPreferredSize(new Dimension(200, 35));
        btnAssign.setFocusPainted(false);

        gbc.gridx = 0; gbc.gridy = 2; 
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        card.add(btnAssign, gbc);

        // == Status Message ==
        gbc.gridy = 3;
        card.add(lblStatus, gbc);

        cardWrapper.add(card);
        add(cardWrapper, BorderLayout.CENTER);

        // ===== ACTION LISTENER =====
        btnAssign.addActionListener(e -> {
            try {
                int sectionId = Integer.parseInt(tfSectionId.getText().trim());
                int instructorId = Integer.parseInt(tfInstructorId.getText().trim());

                boolean ok = service.assignInstructor(sectionId, instructorId);

                if (ok) {
                    lblStatus.setForeground(new Color(0, 128, 0));
                    lblStatus.setText("✔  Instructor Assigned Successfully!");

                    tfSectionId.setText("");
                    tfInstructorId.setText("");
                } else {
                    lblStatus.setForeground(new Color(200, 0, 0));
                    lblStatus.setText("✖  Failed to assign instructor!");
                }

            } catch (Exception ex) {
                lblStatus.setForeground(new Color(200, 0, 0));
                lblStatus.setText("⚠  Invalid input format!");
            }

            lblStatus.revalidate();
            lblStatus.repaint();
        });

    }
}
