// package edu.univ.erp.ui.student;

// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.StudentService;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;

// public class GradesPanel extends JPanel {

//     private final StudentService studentService = new StudentService();

//     public GradesPanel() {
//         this(SessionManager.getUserId());
//     }

//     public GradesPanel(int studentId) {

//         if (!"STUDENT".equals(SessionManager.getRole())) {
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied", SwingConstants.CENTER), BorderLayout.CENTER);
//             return;
//         }

//         setLayout(new BorderLayout());

//         String[] cols = {"Course", "Title", "Final Grade"};
//         DefaultTableModel model = new DefaultTableModel(cols, 0);

//         studentService.getGrades(studentId).forEach(row -> {
//             String letter = row[2];
//             double points = studentService.getPointsForGrade(letter);
//             model.addRow(new Object[]{
//                     row[0],
//                     row[1],
//                     letter + " (" + points + ")"
//             });
//         });

//         JTable table = new JTable(model);
//         add(new JScrollPane(table), BorderLayout.CENTER);
//     }
// }


package edu.univ.erp.ui.student;

import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.StudentService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GradesPanel extends JPanel {

    private final StudentService studentService = new StudentService();

    public GradesPanel() {
        this(SessionManager.getUserId());
    }

    public GradesPanel(int studentId) {

        if (!"STUDENT".equals(SessionManager.getRole())) {
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied", SwingConstants.CENTER), BorderLayout.CENTER);
            return;
        }

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("My Grades", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        add(header, BorderLayout.NORTH);

        // ===== TABLE MODEL =====
        String[] cols = {"Course", "Title", "Final Grade"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        studentService.getGrades(studentId).forEach(row -> {
            String letter = row[2];
            double points = studentService.getPointsForGrade(letter);
            model.addRow(new Object[]{
                    row[0],
                    row[1],
                    letter + " (" + points + ")"
            });
        });

        // ===== TABLE =====
        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // ===== CELL RENDERER FOR COLORFUL GRADES =====
        DefaultTableCellRenderer gradeRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object value, boolean isSel, boolean hasFocus, int row, int col) {

                JLabel lbl = (JLabel) super.getTableCellRendererComponent(tbl, value, isSel, hasFocus, row, col);

                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setOpaque(true);

                String val = value.toString().substring(0, 1);  // A/B/C/D/F

                switch (val) {
                    case "A" -> lbl.setBackground(new Color(76, 175, 80));   // Green
                    case "B" -> lbl.setBackground(new Color(33, 150, 243));  // Blue
                    case "C" -> lbl.setBackground(new Color(255, 193, 7));   // Yellow
                    case "D" -> lbl.setBackground(new Color(255, 152, 0));   // Orange
                    case "F" -> lbl.setBackground(new Color(244, 67, 54));   // Red
                }

                lbl.setForeground(Color.WHITE);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));

                if (isSel) {
                    lbl.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                }

                return lbl;
            }
        };

        table.getColumnModel().getColumn(2).setCellRenderer(gradeRenderer);

        // ===== SCROLL PANEL =====
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        add(scroll, BorderLayout.CENTER);
    }
}
