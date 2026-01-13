// package edu.univ.erp.ui.admin;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.service.AdminService;

// import javax.swing.*;
// import java.awt.*;

// public class MaintenancePanel extends JPanel {

//     private final AdminService service = new AdminService();

//     public MaintenancePanel() {

//         AccessControl.requireRole("ADMIN");
//         setLayout(new GridLayout(3, 1, 10, 10));

//         JCheckBox chk = new JCheckBox("Enable Maintenance Mode");
//         chk.setSelected(service.isMaintenanceOn());

//         JButton btnSave = new JButton("Save");
//         JLabel status = new JLabel("", SwingConstants.CENTER);

//         add(chk); add(btnSave); add(status);

//         btnSave.addActionListener(e -> {
//             boolean ok = service.setMaintenanceMode(chk.isSelected());
//             status.setText(ok ? "✔ Saved!" : "❌ Failed!");
//         });
//     }
// }

package edu.univ.erp.ui.admin;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.service.AdminService;

import javax.swing.*;
import java.awt.*;

public class MaintenancePanel extends JPanel {

    private final AdminService service = new AdminService();

    public MaintenancePanel() {

        AccessControl.requireRole("ADMIN");

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("Maintenance Mode", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // ===== WRAPPER (Center alignment) =====
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(Color.WHITE);

        // ===== CARD PANEL =====
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.CENTER;

        // ===== Maintenance Checkbox =====
        JCheckBox chk = new JCheckBox("Enable Maintenance Mode");
        chk.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        chk.setSelected(service.isMaintenanceOn());
        chk.setBackground(new Color(245, 245, 245));

        gbc.gridx = 0; gbc.gridy = 0;
        card.add(chk, gbc);

        // ===== Save Button =====
        JButton btnSave = new JButton("Save");
        btnSave.setBackground(new Color(0, 123, 255));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnSave.setPreferredSize(new Dimension(180, 40));
        btnSave.setFocusPainted(false);

        gbc.gridy = 1;
        card.add(btnSave, gbc);

        // ===== Status Label =====
        JLabel lblStatus = new JLabel("", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 16));
        lblStatus.setPreferredSize(new Dimension(280, 30));

        gbc.gridy = 2;
        card.add(lblStatus, gbc);

        wrapper.add(card);
        add(wrapper, BorderLayout.CENTER);

        // ===== LOGIC (unchanged) =====
        btnSave.addActionListener(e -> {
            boolean ok = service.setMaintenanceMode(chk.isSelected());

            if (ok) {
                lblStatus.setForeground(new Color(0, 128, 0));
                lblStatus.setText("✔  Settings Saved!");
            } else {
                lblStatus.setForeground(Color.RED);
                lblStatus.setText("✖  Failed to Save!");
            }

            lblStatus.revalidate();
            lblStatus.repaint();
        });
    }
}


