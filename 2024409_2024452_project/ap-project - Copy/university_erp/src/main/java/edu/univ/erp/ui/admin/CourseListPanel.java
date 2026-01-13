// package edu.univ.erp.ui.admin;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.service.AdminService;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;

// public class CourseListPanel extends JPanel {

//     private final AdminService service = new AdminService();

//     public CourseListPanel() {

//         AccessControl.requireRole("ADMIN");
//         setLayout(new BorderLayout());

//         DefaultTableModel model = new DefaultTableModel(
//                 new String[]{"ID", "Code", "Title", "Credits"}, 0
//         );

//         service.getAllCourses().forEach(c ->
//                 model.addRow(new Object[]{
//                         c.getCourseId(), c.getCode(), c.getTitle(), c.getCredits()
//                 }));

//         add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
//     }
// }



package edu.univ.erp.ui.admin;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.service.AdminService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CourseListPanel extends JPanel {

    private final AdminService service = new AdminService();

    public CourseListPanel() {

        AccessControl.requireRole("ADMIN");

        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));

        // ------------ HEADER ------------
        JLabel title = new JLabel("Course List", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // ------------ TABLE MODEL ------------
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Course ID", " Course Code", "Title", "Credits"}, 0
        );

        service.getAllCourses().forEach(c ->
                model.addRow(new Object[]{
                        c.getCourseId(), c.getCode(), c.getTitle(), c.getCredits()
                })
        );

        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));

        // Center-align ID + Credits
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(center);
        table.getColumnModel().getColumn(3).setCellRenderer(center);

        // Zebra striping
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object val, boolean sel, boolean focus, int row, int col) {

                Component c = super.getTableCellRendererComponent(tbl, val, sel, focus, row, col);
                if (!sel) c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245));
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        add(scroll, BorderLayout.CENTER);
    }
}
