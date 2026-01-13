// package edu.univ.erp.ui.admin;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.service.AdminService;

// import javax.swing.*;
// import java.awt.*;

// public class AddSectionPanel extends JPanel {

//     private final AdminService service = new AdminService();

//     public AddSectionPanel() {

//         AccessControl.requireRole("ADMIN");
//         setLayout(new GridLayout(8, 2, 5, 5));

//         JTextField tfCourseId = new JTextField();
//         JTextField tfInstructorId = new JTextField();
//         JTextField tfDayTime = new JTextField();
//         JTextField tfRoom = new JTextField();
//         JTextField tfCapacity = new JTextField();
//         JTextField tfSemester = new JTextField();
//         JTextField tfYear = new JTextField();
//         JTextField tfDropDeadline = new JTextField();

//         JButton btnSave = new JButton("Create Section");

//         add(new JLabel("Course ID:")); add(tfCourseId);
//         add(new JLabel("Instructor ID:")); add(tfInstructorId);
//         add(new JLabel("Day/Time:")); add(tfDayTime);
//         add(new JLabel("Room:")); add(tfRoom);
//         add(new JLabel("Capacity:")); add(tfCapacity);
//         add(new JLabel("Semester:")); add(tfSemester);
//         add(new JLabel("Year:")); add(tfYear);
//         add(new JLabel("Drop Deadline (YYYY-MM-DD):")); add(tfDropDeadline);
//         add(new JLabel("")); add(btnSave);

//         btnSave.addActionListener(e -> {
//             try {
//                 boolean ok = service.addSection(
//                         Integer.parseInt(tfCourseId.getText()),
//                         Integer.parseInt(tfInstructorId.getText()),
//                         tfDayTime.getText().trim(),
//                         tfRoom.getText().trim(),
//                         Integer.parseInt(tfCapacity.getText()),
//                         tfSemester.getText().trim(),
//                         Integer.parseInt(tfYear.getText()),
//                         tfDropDeadline.getText().trim()
//                 );

//                 JOptionPane.showMessageDialog(this,
//                         ok ? "Section Created!" : "Failed to Create Section");

//             } catch (Exception ex) {
//                 JOptionPane.showMessageDialog(this, "Invalid Input!");
//             }
//         });
//     }
// }

package edu.univ.erp.ui.admin;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.service.AdminService;

import javax.swing.*;
import java.awt.*;

public class AddSectionPanel extends JPanel {

    private final AdminService service = new AdminService();

    public AddSectionPanel() {

        AccessControl.requireRole("ADMIN");

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel title = new JLabel("Create New Section", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // ===== MAIN FORM PANEL (inside scroll pane) =====
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(10, 20, 10, 20);
        gc.fill = GridBagConstraints.HORIZONTAL;

        // Text fields
        JTextField tfCourseId = new JTextField();
        JTextField tfInstructorId = new JTextField();
        JTextField tfDayTime = new JTextField();
        JTextField tfRoom = new JTextField();
        JTextField tfCapacity = new JTextField();
        JTextField tfSemester = new JTextField();
        JTextField tfYear = new JTextField();
        JTextField tfDropDeadline = new JTextField();

        int row = 0;
        addField(form, gc, row++, "Course ID:", tfCourseId);
        addField(form, gc, row++, "Instructor ID:", tfInstructorId);
        addField(form, gc, row++, "Day / Time:", tfDayTime);
        addField(form, gc, row++, "Room:", tfRoom);
        addField(form, gc, row++, "Capacity:", tfCapacity);
        addField(form, gc, row++, "Semester:", tfSemester);
        addField(form, gc, row++, "Year:", tfYear);
        addField(form, gc, row++, "Drop Deadline (YYYY-MM-DD):", tfDropDeadline);

        // Wrap form inside scroll pane (THIS FIXES COLLAPSE)
        JScrollPane scrollPane = new JScrollPane(form);
        scrollPane.setBorder(null);
        scrollPane.setBackground(Color.WHITE);
        scrollPane.getVerticalScrollBar().setUnitIncrement(14);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Without this, GridBag collapses — this fixes it:
        form.setPreferredSize(new Dimension(500, row * 80));

        add(scrollPane, BorderLayout.CENTER);

        // ===== FOOTER BUTTON =====
        JButton btnSave = new JButton("Create Section");
        btnSave.setPreferredSize(new Dimension(200, 45));
        btnSave.setBackground(new Color(0, 123, 255));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnSave.setFocusPainted(false);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(btnSave);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(25, 0, 35, 0));

        add(btnPanel, BorderLayout.SOUTH);

        // ===== LOGIC (UNCHANGED) =====
        btnSave.addActionListener(e -> {
            try {
                boolean ok = service.addSection(
                        Integer.parseInt(tfCourseId.getText()),
                        Integer.parseInt(tfInstructorId.getText()),
                        tfDayTime.getText().trim(),
                        tfRoom.getText().trim(),
                        Integer.parseInt(tfCapacity.getText()),
                        tfSemester.getText().trim(),
                        Integer.parseInt(tfYear.getText()),
                        tfDropDeadline.getText().trim()
                );

                JOptionPane.showMessageDialog(this,
                        ok ? "Section Created!" : "Failed to Create Section");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input!");
            }
        });
    }

    // Helper to add label + field using GridBagLayout
    private void addField(JPanel panel, GridBagConstraints gc, int row,
                          String labelText, JTextField field) {

        gc.gridy = row;

        gc.gridx = 0;
        gc.weightx = 0.3;
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        panel.add(label, gc);

        gc.gridx = 1;
        gc.weightx = 0.7;
        field.setPreferredSize(new Dimension(240, 30));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        panel.add(field, gc);
    }
}

