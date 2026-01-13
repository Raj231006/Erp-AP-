// package edu.univ.erp.ui.admin;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.service.AdminService;

// import javax.swing.*;
// import java.awt.*;

// public class AddUserPanel extends JPanel {

//     private final AdminService service = new AdminService();

//     public AddUserPanel() {

//         AccessControl.requireRole("ADMIN");
//         setLayout(new GridLayout(4, 2, 10, 10));

//         JTextField tfUsername = new JTextField();
//         JPasswordField pfPassword = new JPasswordField();
//         JComboBox<String> cbRole = new JComboBox<>(new String[]{"STUDENT", "INSTRUCTOR", "ADMIN"});
//         JButton btnSave = new JButton("Save");
//         JLabel status = new JLabel("", SwingConstants.CENTER);

//         add(new JLabel("Username:")); add(tfUsername);
//         add(new JLabel("Password:")); add(pfPassword);
//         add(new JLabel("Role:")); add(cbRole);
//         add(btnSave); add(status);

//         btnSave.addActionListener(e -> {
//             String username = tfUsername.getText().trim();
//             String password = new String(pfPassword.getPassword());
//             String role = cbRole.getSelectedItem().toString();

//             if (username.isEmpty() || password.isEmpty()) {
//                 status.setText("All fields required!");
//                 return;
//             }

//             int id = service.addUser(username, password, role);
//             status.setText(id > 0 ? "✔ User created: " + id : "❌ Failed!");
//         });
//     }
// }
package edu.univ.erp.ui.admin;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.service.AdminService;

import javax.swing.*;
import java.awt.*;

public class AddUserPanel extends JPanel {

    private final AdminService service = new AdminService();

    public AddUserPanel() {

        AccessControl.requireRole("ADMIN");
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== Header =====
        JLabel header = new JLabel("Create New User", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // ===== Form Panel (Card Style) =====
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        JPanel card = new JPanel(new GridBagLayout());
        card.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        card.setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JTextField tfUsername = new JTextField(16);
        JPasswordField pfPassword = new JPasswordField(16);
        JComboBox<String> cbRole =
                new JComboBox<>(new String[]{"STUDENT", "INSTRUCTOR", "ADMIN"});

        JLabel lblStatus = new JLabel("", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 15)); 
        lblStatus.setPreferredSize(new Dimension(280, 30));
        lblStatus.setOpaque(false);


        // Row 1 - Username
        gbc.gridx = 0; gbc.gridy = 0;
        card.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        card.add(tfUsername, gbc);

        // Row 2 - Password
        gbc.gridx = 0; gbc.gridy = 1;
        card.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        card.add(pfPassword, gbc);

        // Row 3 - Role
        gbc.gridx = 0; gbc.gridy = 2;
        card.add(new JLabel("Role:"), gbc);

        gbc.gridx = 1;
        card.add(cbRole, gbc);

        // Row 4 - Button
        JButton btnSave = new JButton("Create User");
        btnSave.setBackground(new Color(33, 150, 243));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnSave.setFocusPainted(false);
        btnSave.setPreferredSize(new Dimension(180, 35));

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        card.add(btnSave, gbc);

        // Status Label
        gbc.gridy = 4;
        card.add(lblStatus, gbc);

        form.add(card);
        add(form, BorderLayout.CENTER);

        // ===== Button Action =====
        btnSave.addActionListener(e -> {
            String username = tfUsername.getText().trim();
            String password = new String(pfPassword.getPassword());
            String role = cbRole.getSelectedItem().toString();

            if (username.isEmpty() || password.isEmpty()) {
                lblStatus.setForeground(new Color(220, 0, 0));
                lblStatus.setText("⚠  All fields are required!");
                lblStatus.revalidate();
                lblStatus.repaint();
                return;
            }

            int id = service.addUser(username, password, role);

            if (id > 0) {
                lblStatus.setForeground(new Color(0, 140, 0));
                lblStatus.setText("✔  User created successfully!  ID: " + id);

                tfUsername.setText("");
                pfPassword.setText("");
            } else {
                lblStatus.setForeground(new Color(220, 0, 0));
                lblStatus.setText("✖  Failed to create user!");
            }

            lblStatus.revalidate();
            lblStatus.repaint();
        });

    }
}

