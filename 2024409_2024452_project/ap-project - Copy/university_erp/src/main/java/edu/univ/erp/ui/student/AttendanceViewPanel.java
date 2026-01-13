// package edu.univ.erp.ui.student;

// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.StudentService;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;

// public class AttendanceViewPanel extends JPanel {

//     private final StudentService service = new StudentService();

//     public AttendanceViewPanel() {
//         this(SessionManager.getUserId());
//     }

//     public AttendanceViewPanel(int studentId) {

//         if (!"STUDENT".equals(SessionManager.getRole())) {
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied", SwingConstants.CENTER), BorderLayout.CENTER);
//             return;
//         }

//         setLayout(new BorderLayout());
//         DefaultTableModel model = new DefaultTableModel(
//                 new String[]{"Course", "Title", "Date", "Status"}, 0);

//         service.getAttendance(studentId).forEach(model::addRow);

//         add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
//     }
// }

package edu.univ.erp.ui.student;

import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.StudentService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AttendanceViewPanel extends JPanel {

    private final StudentService service = new StudentService();

    public AttendanceViewPanel() {
        this(SessionManager.getUserId());
    }

    public AttendanceViewPanel(int studentId) {

        if (!"STUDENT".equals(SessionManager.getRole())) {
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied", SwingConstants.CENTER), BorderLayout.CENTER);
            return;
        }

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("My Attendance", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));

        add(header, BorderLayout.NORTH);

        // ===== TABLE MODEL =====
        String[] cols = {"Course", "Title", "Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        service.getAttendance(studentId).forEach(model::addRow);

        // ===== TABLE =====
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        // CENTER align Date column
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(2).setCellRenderer(center);

        // ===== STATUS COLOR BADGE =====
        table.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object value, boolean isSelected,
                    boolean hasFocus, int row, int col) {

                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        tbl, value, isSelected, hasFocus, row, col);

                lbl.setOpaque(true);
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));

                String status = value.toString().toUpperCase();

                switch (status) {
                    case "PRESENT" -> lbl.setBackground(new Color(76, 175, 80));  // green
                    case "ABSENT" -> lbl.setBackground(new Color(244, 67, 54));   // red
                    case "LATE" -> lbl.setBackground(new Color(255, 152, 0));     // orange
                    default -> lbl.setBackground(new Color(33, 150, 243));        // default blue
                }

                lbl.setForeground(Color.WHITE);

                if (isSelected)
                    lbl.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                return lbl;
            }
        });

        // ===== SCROLL PANE =====
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        add(scroll, BorderLayout.CENTER);
    }
}
