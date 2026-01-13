// package edu.univ.erp.ui.instructor;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.InstructorService;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.time.LocalDate;
// import java.util.List;

// public class AttendancePanel extends JPanel {

//     private final InstructorService service = new InstructorService();

//     public AttendancePanel() {

//         if (!AccessControl.requireRole("INSTRUCTOR")) {
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER), BorderLayout.CENTER);
//             return;
//         }

//         int instructorId = SessionManager.getUserId();

//         setLayout(new BorderLayout());

//         JComboBox<String> cmbSections = new JComboBox<>();
//         service.getSectionsForInstructor(instructorId)
//                 .forEach(s -> cmbSections.addItem(s[0] + " - " + s[1]));

//         DefaultTableModel model = new DefaultTableModel(
//                 new String[]{"Enrollment ID", "Student", "Status"}, 0
//         );
//         JTable table = new JTable(model);

//         JButton btnLoad = new JButton("Load Students");
//         JButton btnSave = new JButton("Save Attendance");

//         JPanel top = new JPanel();
//         top.add(new JLabel("Select Section:"));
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
//                 model.addRow(new Object[]{s[0], s[1], "PRESENT"});
//             }
//         });

//         btnSave.addActionListener(e -> {
//             if (model.getRowCount() == 0) {
//                 JOptionPane.showMessageDialog(this, "No rows to save.");
//                 return;
//             }

//             String date = LocalDate.now().toString();
//             for (int i = 0; i < model.getRowCount(); i++) {
//                 int enrollmentId = Integer.parseInt(model.getValueAt(i, 0).toString());
//                 String status = model.getValueAt(i, 2).toString();
//                 boolean ok = service.saveAttendance(enrollmentId, date, status);
//                 if (!ok) {
//                     JOptionPane.showMessageDialog(this, "Failed to save attendance for row " + (i + 1));
//                     return;
//                 }
//             }

//             JOptionPane.showMessageDialog(this, "Attendance saved!");
//         });
//     }
// }

package edu.univ.erp.ui.instructor;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.InstructorService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class AttendancePanel extends JPanel {

    private final InstructorService service = new InstructorService();

    public AttendancePanel() {

        if (!AccessControl.requireRole("INSTRUCTOR")) {
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER), BorderLayout.CENTER);
            return;
        }

        int instructorId = SessionManager.getUserId();

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("Record Attendance", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // ===== Card Wrapper =====
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Color.WHITE);
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(wrapper, BorderLayout.CENTER);

        // ===== TOP BAR (Select Section) =====
        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        top.setBackground(Color.WHITE);

        JComboBox<String> cmbSections = new JComboBox<>();
        cmbSections.setPreferredSize(new Dimension(250, 28));

        // Load instructor sections
        service.getSectionsForInstructor(instructorId)
                .forEach(s -> cmbSections.addItem(s[0] + " - " + s[1]));

        JButton btnLoadStudents = new JButton("Load Students");
        btnLoadStudents.setBackground(new Color(33, 150, 243));
        btnLoadStudents.setForeground(Color.WHITE);
        btnLoadStudents.setFocusPainted(false);

        top.add(new JLabel("Select Section:"));
        top.add(cmbSections);
        top.add(btnLoadStudents);

        wrapper.add(top, BorderLayout.NORTH);

        // ===== TABLE =====
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Enrollment ID", "Student", "Status"}, 0
        );

        JTable table = new JTable(model);
        table.setRowHeight(28);
        // 🔥🔥🔥 FIX #1: make Status column a dropdown
        TableColumn statusColumn = table.getColumnModel().getColumn(2);
        statusColumn.setCellEditor(
                new DefaultCellEditor(new JComboBox<>(new String[]{"PRESENT", "ABSENT", "LATE"}))
        );

        JScrollPane scrollPane = new JScrollPane(table);

        wrapper.add(scrollPane, BorderLayout.CENTER);

        // ===== SAVE BUTTON =====
        JButton btnSave = new JButton("Save Attendance");
        btnSave.setPreferredSize(new Dimension(180, 35));
        btnSave.setBackground(new Color(76, 175, 80));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);

        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        bottom.add(btnSave);

        wrapper.add(bottom, BorderLayout.SOUTH);

        // ========= ACTIONS =========

        // Load Students
        btnLoadStudents.addActionListener(e -> {
            model.setRowCount(0);
            if (cmbSections.getSelectedItem() == null) return;

            int sectionId = Integer.parseInt(cmbSections.getSelectedItem().toString().split(" ")[0]);
            List<String[]> list = service.getStudentsInSection(sectionId);

            for (String[] s : list) {
                model.addRow(new Object[]{s[0], s[1], "PRESENT"});
            }
        });

        // Save Attendance
        btnSave.addActionListener(e -> {
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No rows to save.");
                return;
            }

            String date = LocalDate.now().toString();

            for (int i = 0; i < model.getRowCount(); i++) {
                int enrollmentId = Integer.parseInt(model.getValueAt(i, 0).toString());
                String status = model.getValueAt(i, 2).toString();

                boolean ok = service.saveAttendance(enrollmentId, date, status);
                if (!ok) {
                    JOptionPane.showMessageDialog(this, "Failed to save row " + (i + 1));
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "✔ Attendance Saved!");
        });
    }
}
