// package edu.univ.erp.ui.admin;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.service.AdminService;

// import javax.swing.*;
// import java.awt.*;

// public class EditDropDeadlinePanel extends JPanel {

//     private final AdminService service = new AdminService();

//     public EditDropDeadlinePanel() {

//         AccessControl.requireRole("ADMIN");
//         setLayout(new GridLayout(4, 2, 10, 10));

//         JTextField tfSectionId = new JTextField();
//         JTextField tfDeadline = new JTextField();
//         JButton btnSave = new JButton("Update");
//         JLabel status = new JLabel("", SwingConstants.CENTER);

//         add(new JLabel("Section ID:")); add(tfSectionId);
//         add(new JLabel("Drop Deadline (YYYY-MM-DD):")); add(tfDeadline);
//         add(btnSave); add(status);

//         btnSave.addActionListener(e -> {
//             try {
//                 boolean ok = service.updateDropDeadline(
//                         Integer.parseInt(tfSectionId.getText()),
//                         tfDeadline.getText().trim()
//                 );

//                 status.setText(ok ? "✔ Updated!" : "❌ Failed!");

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

public class EditDropDeadlinePanel extends JPanel {

    private final AdminService service = new AdminService();

    public EditDropDeadlinePanel() {

        AccessControl.requireRole("ADMIN");

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("Edit Section Drop Deadline", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // ===== MAIN FORM PANEL (CARD STYLE) =====
        JPanel cardWrapper = new JPanel(new GridBagLayout());
        cardWrapper.setBackground(Color.WHITE);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.anchor = GridBagConstraints.WEST;

        // Fields
        JTextField tfSectionId = new JTextField(16);
        JTextField tfDeadline = new JTextField(16);

        JLabel lblStatus = new JLabel("", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 16));
        lblStatus.setPreferredSize(new Dimension(280, 30));

        // ===== Row 1: Section ID =====
        gbc.gridx = 0; gbc.gridy = 0;
        card.add(new JLabel("Section ID:"), gbc);

        gbc.gridx = 1;
        card.add(tfSectionId, gbc);

        // ===== Row 2: Deadline =====
        gbc.gridx = 0; gbc.gridy = 1;
        card.add(new JLabel("Drop Deadline (YYYY-MM-DD):"), gbc);

        gbc.gridx = 1;
        card.add(tfDeadline, gbc);

        // ===== Row 3: Save Button =====
        JButton btnSave = new JButton("Update Deadline");
        btnSave.setBackground(new Color(0, 123, 255));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnSave.setPreferredSize(new Dimension(200, 35));
        btnSave.setFocusPainted(false);

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        card.add(btnSave, gbc);

        // ===== Row 4 — Status Label =====
        gbc.gridy = 3;
        card.add(lblStatus, gbc);

        cardWrapper.add(card);
        add(cardWrapper, BorderLayout.CENTER);

        // ===== LOGIC (UNCHANGED) =====
        btnSave.addActionListener(e -> {
            try {
                boolean ok = service.updateDropDeadline(
                        Integer.parseInt(tfSectionId.getText().trim()),
                        tfDeadline.getText().trim()
                );

                if (ok) {
                    lblStatus.setForeground(new Color(0, 128, 0));
                    lblStatus.setText("✔  Deadline Updated!");

                    tfSectionId.setText("");
                    tfDeadline.setText("");
                } else {
                    lblStatus.setForeground(new Color(200, 0, 0));
                    lblStatus.setText("✖  Update Failed!");
                }

            } catch (Exception ex) {
                lblStatus.setForeground(new Color(200, 0, 0));
                lblStatus.setText("⚠  Invalid Input!");
            }

            lblStatus.revalidate();
            lblStatus.repaint();
        });
    }
}

