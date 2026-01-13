// package edu.univ.erp.ui.instructor;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.InstructorService;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.util.List;

// public class GradeEntryPanel extends JPanel {

//     private final InstructorService service = new InstructorService();

//     public GradeEntryPanel() {

//         if (!AccessControl.requireRole("INSTRUCTOR")) {
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER),
//                     BorderLayout.CENTER);
//             return;
//         }

//         setLayout(new BorderLayout());

//         JLabel lbl = new JLabel("Select Section:", SwingConstants.CENTER);
//         JComboBox<String> cmbSections = new JComboBox<>();

//         int instructorId = SessionManager.getUserId();
//         service.getSectionsForInstructor(instructorId)
//                 .forEach(s -> cmbSections.addItem(s[0] + " - " + s[1] + " (" + s[2] + ")"));

//         DefaultTableModel model = new DefaultTableModel(
//                 new String[]{"Enrollment ID", "Student", "Component", "Score", "Weight"}, 0
//         );
//         JTable table = new JTable(model);

//         JButton btnLoad = new JButton("Load Students");
//         JButton btnSave = new JButton("Save Grades");

//         JPanel top = new JPanel(new FlowLayout());
//         top.add(lbl);
//         top.add(cmbSections);
//         top.add(btnLoad);

//         add(top, BorderLayout.NORTH);
//         add(new JScrollPane(table), BorderLayout.CENTER);
//         add(btnSave, BorderLayout.SOUTH);

//         btnLoad.addActionListener(e -> {
//             model.setRowCount(0);
//             if (cmbSections.getSelectedItem() == null) return;
//             int sectionId = Integer.parseInt(cmbSections.getSelectedItem().toString().split(" ")[0]);
//             List<String[]> students = service.getStudentsInSection(sectionId);
//             for (String[] s : students) {
//                 model.addRow(new Object[]{s[0], s[1], "", "", "100"}); // Default weight = 100
//             }
//         });

//         btnSave.addActionListener(e -> {

//             // 🔹 IMPORTANT FIX — Commit last edited value
//             if (table.isEditing()) {
//                 table.getCellEditor().stopCellEditing();
//             }

//             for (int i = 0; i < model.getRowCount(); i++) {

//                 String component = (model.getValueAt(i, 2) == null) ? "" : model.getValueAt(i, 2).toString();
//                 String scoreStr = (model.getValueAt(i, 3) == null) ? "" : model.getValueAt(i, 3).toString();
//                 String weightStr = (model.getValueAt(i, 4) == null) ? "100" : model.getValueAt(i, 4).toString();

//                 if (component.isBlank() || scoreStr.isBlank()) continue;

//                 try {
//                     int enrollmentId = Integer.parseInt(model.getValueAt(i, 0).toString());
//                     double score = Double.parseDouble(scoreStr);
//                     double weight = Double.parseDouble(weightStr);

//                     boolean ok = service.saveGrade(enrollmentId, component, score, weight);
//                     if (!ok) {
//                         JOptionPane.showMessageDialog(this,
//                                 "Failed to save grade for row " + (i + 1),
//                                 "Error",
//                                 JOptionPane.ERROR_MESSAGE);
//                         return;
//                     }

//                 } catch (Exception ex) {
//                     JOptionPane.showMessageDialog(this,
//                             "Invalid number at row " + (i + 1),
//                             "Error",
//                             JOptionPane.ERROR_MESSAGE
//                     );
//                     return;
//                 }
//             }

//             JOptionPane.showMessageDialog(this, "Grades saved successfully!");
//         });
//     }
// }
package edu.univ.erp.ui.instructor;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.InstructorService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class GradeEntryPanel extends JPanel {

    private final InstructorService service = new InstructorService();

    public GradeEntryPanel() {

        // Role check
        if (!AccessControl.requireRole("INSTRUCTOR")) {
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER),
                    BorderLayout.CENTER);
            return;
        }

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("Enter Grades", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        add(header, BorderLayout.NORTH);

        // ===== CARD WRAPPER =====
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Color.WHITE);
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        add(wrapper, BorderLayout.CENTER);

        // ===== TOP SELECTION BAR =====
        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        top.setBackground(Color.WHITE);

        JLabel lblSelect = new JLabel("Select Section:");
        lblSelect.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JComboBox<String> cmbSections = new JComboBox<>();
        cmbSections.setPreferredSize(new Dimension(260, 32));
        cmbSections.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        int instructorId = SessionManager.getUserId();
        service.getSectionsForInstructor(instructorId)
                .forEach(s -> cmbSections.addItem(s[0] + " - " + s[1] + " (" + s[2] + ")"));

        JButton btnLoad = new JButton("Load Students");
        btnLoad.setBackground(new Color(33, 150, 243));
        btnLoad.setForeground(Color.WHITE);
        btnLoad.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLoad.setFocusPainted(false);
        btnLoad.setPreferredSize(new Dimension(150, 32));

        top.add(lblSelect);
        top.add(cmbSections);
        top.add(btnLoad);

        wrapper.add(top, BorderLayout.NORTH);

        // ===== TABLE =====
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Enrollment ID", "Student", "Component", "Score", "Weight"}, 0
        );

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(table);
        wrapper.add(scroll, BorderLayout.CENTER);

        // ===== SAVE BUTTON =====
        JButton btnSave = new JButton("Save Grades");
        btnSave.setBackground(new Color(76, 175, 80));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnSave.setFocusPainted(false);
        btnSave.setPreferredSize(new Dimension(180, 38));

        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        bottom.add(btnSave);

        wrapper.add(bottom, BorderLayout.SOUTH);

        // ===== ACTIONS =====

        // Load Students
        btnLoad.addActionListener(e -> {
            model.setRowCount(0);
            if (cmbSections.getSelectedItem() == null) return;

            int sectionId = Integer.parseInt(cmbSections.getSelectedItem().toString().split(" ")[0]);
            List<String[]> students = service.getStudentsInSection(sectionId);

            for (String[] s : students) {
                model.addRow(new Object[]{s[0], s[1], "", "", "100"}); // default weight
            }
        });

        // Save Grades
        btnSave.addActionListener(e -> {

            // Important: commit any active cell edit
            if (table.isEditing()) {
                table.getCellEditor().stopCellEditing();
            }

            for (int i = 0; i < model.getRowCount(); i++) {

                String component = safe(model.getValueAt(i, 2));
                String scoreStr = safe(model.getValueAt(i, 3));
                String weightStr = safe(model.getValueAt(i, 4));

                if (component.isBlank() || scoreStr.isBlank()) continue;

                try {
                    int enrollmentId = Integer.parseInt(model.getValueAt(i, 0).toString());
                    double score = Double.parseDouble(scoreStr);
                    double weight = Double.parseDouble(weightStr);

                    boolean ok = service.saveGrade(enrollmentId, component, score, weight);
                    if (!ok) {
                        JOptionPane.showMessageDialog(this,
                                "Failed to save row " + (i + 1),
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Invalid input at row " + (i + 1),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "✔ Grades saved successfully!");
        });
    }

    private String safe(Object o) {
        return o == null ? "" : o.toString();
    }
}




