// package edu.univ.erp.ui.admin;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.service.AdminService;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;

// public class SectionListPanel extends JPanel {

//     private final AdminService service = new AdminService();

//     public SectionListPanel() {

//         AccessControl.requireRole("ADMIN");
//         setLayout(new BorderLayout());

//         DefaultTableModel model = new DefaultTableModel(
//                 new String[]{"Section", "Course", "Instructor", "Time", "Room", "Cap", "Sem", "Year", "Drop"}, 0
//         );

//         service.getAdminSectionList().forEach(model::addRow);

//         JTable table = new JTable(model);
//         table.setAutoCreateRowSorter(true);

//         add(new JScrollPane(table), BorderLayout.CENTER);
//     }
// }

package edu.univ.erp.ui.admin;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.service.AdminService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SectionListPanel extends JPanel {

    private final AdminService service = new AdminService();

    public SectionListPanel() {

        AccessControl.requireRole("ADMIN");

        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));

        // ---------------- HEADER ----------------
        JLabel header = new JLabel("Section List", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(header, BorderLayout.NORTH);

        // ---------------- TABLE MODEL ----------------
        DefaultTableModel model = new DefaultTableModel(
                new String[]{
                        "Section", "Course", "Instructor",
                        "Time", "Room", "Cap", "Sem", "Year", "Drop Deadline"
                }, 0
        );

        // >>> Your original logic (unchanged)
        service.getAdminSectionList().forEach(model::addRow);

        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.setRowHeight(28);
        table.setFillsViewportHeight(true);

        table.setShowGrid(true);
        table.setGridColor(new Color(225, 225, 225));

        table.setAutoCreateRowSorter(true); // sorting enabled
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        // ---------------- Zebra striping renderer ----------------
        DefaultTableCellRenderer zebraRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object value, boolean isSelected,
                    boolean hasFocus, int row, int col
            ) {
                Component c = super.getTableCellRendererComponent(
                        tbl, value, isSelected, hasFocus, row, col
                );

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240));
                }
                return c;
            }
        };

        // Apply zebra renderer + center alignment for all columns
        zebraRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(zebraRenderer);
        }

        // ---------------- Scroll Pane ----------------
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);

        add(scrollPane, BorderLayout.CENTER);
    }
}
