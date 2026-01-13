// package edu.univ.erp.ui.student;

// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.StudentService;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.util.List;

// public class TimetablePanel extends JPanel {

//     private final StudentService studentService = new StudentService();

//     public TimetablePanel() {
//         this(SessionManager.getUserId());
//     }

//     public TimetablePanel(int studentId) {
//         if (!"STUDENT".equals(SessionManager.getRole())) {
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied", SwingConstants.CENTER), BorderLayout.CENTER);
//             return;
//         }

//         setLayout(new BorderLayout());

//         String[] columns = {"Course Code", "Title", "Day/Time", "Room", "Semester", "Year"};
//         DefaultTableModel model = new DefaultTableModel(columns, 0);

//         List<String[]> rows = studentService.getSchedule(studentId);
//         rows.forEach(model::addRow);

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
import java.util.List;

public class TimetablePanel extends JPanel {

    private final StudentService studentService = new StudentService();

    public TimetablePanel() {
        this(SessionManager.getUserId());
    }

    public TimetablePanel(int studentId) {

        if (!"STUDENT".equals(SessionManager.getRole())) {
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied", SwingConstants.CENTER), BorderLayout.CENTER);
            return;
        }

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("My Timetable", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        add(header, BorderLayout.NORTH);

        // ===== TABLE MODEL =====
        String[] columns = {"Course Code", "Title", "Day / Time", "Room", "Semester", "Year"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<String[]> rows = studentService.getSchedule(studentId);
        rows.forEach(model::addRow);

        // ===== TABLE =====
        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));

        // Center-align semester + year
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(4).setCellRenderer(center);
        table.getColumnModel().getColumn(5).setCellRenderer(center);

        // ===== SCROLLPANE WITH PADDING =====
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        add(scroll, BorderLayout.CENTER);
    }
}

