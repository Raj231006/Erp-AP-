// package edu.univ.erp.ui.instructor;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.InstructorService;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.util.List;

// public class MySectionsPanel extends JPanel {

//     private final InstructorService service = new InstructorService();

//     public MySectionsPanel() {

//         // RBAC – only INSTRUCTOR
//         if (!AccessControl.requireRole("INSTRUCTOR")) {
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER),
//                     BorderLayout.CENTER);
//             return;
//         }

//         int instructorId = SessionManager.getUserId();

//         setLayout(new BorderLayout());

//         String[] cols = {
//                 "Section ID", "Course Code", "Title",
//                 "Day/Time", "Room", "Semester", "Year"
//         };
//         DefaultTableModel model = new DefaultTableModel(cols, 0);
//         JTable table = new JTable(model);

//         add(new JScrollPane(table), BorderLayout.CENTER);

//         List<String[]> rows = service.getSectionsForInstructor(instructorId);
//         for (String[] row : rows) {
//             model.addRow(row);
//         }
//     }
// }


package edu.univ.erp.ui.instructor;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.InstructorService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MySectionsPanel extends JPanel {

    private final InstructorService service = new InstructorService();

    public MySectionsPanel() {

        // RBAC check
        if (!AccessControl.requireRole("INSTRUCTOR")) {
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER),
                    BorderLayout.CENTER);
            return;
        }

        int instructorId = SessionManager.getUserId();

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ================= HEADER =================
        JLabel header = new JLabel("My Sections", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        add(header, BorderLayout.NORTH);

        // ================= TABLE MODEL =================
        String[] cols = {
                "Section ID", "Course Code", "Title",
                "Day/Time", "Room", "Semester", "Year"
        };

        DefaultTableModel model = new DefaultTableModel(cols, 0);

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));

        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setAutoCreateRowSorter(true); // sorting enabled

        // ========== CENTER ALIGNMENT ==========
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        // ========== ZEBRA TABLE STRIPING ==========
        DefaultTableCellRenderer zebra = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object val, boolean sel, boolean focus, int row, int col) {

                Component c = super.getTableCellRendererComponent(tbl, val, sel, focus, row, col);
                if (!sel) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240));
                }
                return c;
            }
        };
        table.setDefaultRenderer(Object.class, zebra);

        // ================= SCROLL PANE =================
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);

        // ================= LOAD DATA (LOGIC SAME) =================
        List<String[]> rows = service.getSectionsForInstructor(instructorId);
        for (String[] row : rows) {
            model.addRow(row);
        }
    }
}
