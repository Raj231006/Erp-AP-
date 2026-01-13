package edu.univ.erp.ui.auth;

import com.formdev.flatlaf.FlatLightLaf;
import edu.univ.erp.service.AuthService;
import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.auth.UserAuth;          

import edu.univ.erp.ui.admin.AdminDashboard;
import edu.univ.erp.ui.instructor.InstructorDashboard;
import edu.univ.erp.ui.student.StudentDashboard;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final AuthService authService = new AuthService();  // now inside service layer

    public static void launch() {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }

    // ---------------- PLACEHOLDER TEXT FIELD ----------------
    class HintTextField extends JTextField {
        private final String hint;
        public HintTextField(String hint) { this.hint = hint; }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getText().isEmpty()) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(Color.GRAY);
                g2.setFont(getFont().deriveFont(Font.ITALIC));
                g2.drawString(hint, 40, getHeight() / 2 + 5);
                g2.dispose();
            }
        }
    }

    // ---------------- PLACEHOLDER PASSWORD FIELD ----------------
    class HintPasswordField extends JPasswordField {
        private final String hint;
        public HintPasswordField(String hint) { this.hint = hint; }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getPassword().length == 0) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(Color.GRAY);
                g2.setFont(getFont().deriveFont(Font.ITALIC));
                g2.drawString(hint, 40, getHeight() / 2 + 5);
                g2.dispose();
            }
        }
    }

    public LoginFrame() {

        setTitle("University ERP - Login");
        setSize(900, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // ---------------- LEFT IMAGE PANEL ----------------
        Image image;

        try {
            image = ImageIO.read(
                getClass().getResource("/images/login_bg.jpg")
            );
        } catch (Exception ex) {
            throw new RuntimeException("Image not found!", ex);
        }

        Image scaledImage = image.getScaledInstance(450, 520, Image.SCALE_SMOOTH);
        JLabel leftImage = new JLabel(new ImageIcon(scaledImage));


        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(leftImage, BorderLayout.CENTER);

        // ---------------- RIGHT PANEL  ----------------
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(new Color(40, 40, 40));
        rightPanel.setBorder(BorderFactory.createMatteBorder(5, 0, 0, 5, Color.WHITE));

        // ---------------- LOGIN CARD ----------------
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(330, 390));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210), 2),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        JLabel title = new JLabel("University ERP");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(title);
        card.add(Box.createVerticalStrut(25));

        // Username Panel
        JPanel userFieldPanel = new JPanel(new BorderLayout());
        userFieldPanel.setPreferredSize(new Dimension(260, 48));
        userFieldPanel.setMaximumSize(new Dimension(260, 48));
        userFieldPanel.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));

        JLabel userIcon = new JLabel("  👤  ");
        userIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));

        HintTextField usernameField = new HintTextField("Username");
        usernameField.setBorder(null);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        userFieldPanel.add(userIcon, BorderLayout.WEST);
        userFieldPanel.add(usernameField, BorderLayout.CENTER);

        card.add(userFieldPanel);
        card.add(Box.createVerticalStrut(15));

        // Password Panel
        JPanel passFieldPanel = new JPanel(new BorderLayout());
        passFieldPanel.setPreferredSize(new Dimension(260, 48));
        passFieldPanel.setMaximumSize(new Dimension(260, 48));
        passFieldPanel.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));

        JLabel passIcon = new JLabel("  🔒  ");
        passIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));

        HintPasswordField passwordField = new HintPasswordField("Password");
        passwordField.setBorder(null);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        passFieldPanel.add(passIcon, BorderLayout.WEST);
        passFieldPanel.add(passwordField, BorderLayout.CENTER);

        card.add(passFieldPanel);
        card.add(Box.createVerticalStrut(25));

        // LOGIN BUTTON
        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setBackground(Color.BLACK);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setPreferredSize(new Dimension(180, 45));
        loginBtn.setMaximumSize(new Dimension(180, 45));
        card.add(loginBtn);
        card.add(Box.createVerticalStrut(12));

        JLabel messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setForeground(Color.RED);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(messageLabel);

        rightPanel.add(card);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(450);
        splitPane.setEnabled(false);

        add(splitPane);

        // ---------------- LOGIN LOGIC ----------------
        loginBtn.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            UserAuth user = authService.login(username, password);

            if (user != null) {

                SessionManager.setCurrentUser(user);
                dispose();

                switch (user.getRole()) {
                    case "ADMIN":
                        new AdminDashboard().setVisible(true);
                        break;

                    case "INSTRUCTOR":
                        new InstructorDashboard().setVisible(true);
                        break;

                    case "STUDENT":
                        new StudentDashboard().setVisible(true);
                        break;

                    default:
                        JOptionPane.showMessageDialog(this,
                                "Unknown Role: " + user.getRole());
                        SessionManager.clear();
                        new LoginFrame().setVisible(true);
                }

            } else {
                messageLabel.setText("Invalid username or password!");
            }
        });
    }
}
