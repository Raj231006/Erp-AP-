// package edu.univ.erp.ui.instructor;
// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.InstructorService;

// import javax.swing.*;
// import java.awt.*;

// public class ExportGradesPanel extends JPanel {

//     private final InstructorService service = new InstructorService();

//     public ExportGradesPanel() {

//         // RBAC – only INSTRUCTOR
//         if (!AccessControl.requireRole("INSTRUCTOR")) {
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER),
//                     BorderLayout.CENTER);
//             return;
//         }

//         setLayout(new BorderLayout());

//         JComboBox<String> cmbSections = new JComboBox<>();
//         JButton btnExport = new JButton("Export CSV");

//         int instructorId = SessionManager.getUserId();

//         // Load sections through service (no DAO in UI)
//         service.getSectionsForInstructor(instructorId)
//                 .forEach(s -> cmbSections.addItem(s[0] + " - " + s[1] + " (" + s[2] + ")"));

//         JPanel top = new JPanel();
//         top.add(new JLabel("Select Section:"));
//         top.add(cmbSections);

//         add(top, BorderLayout.NORTH);
//         add(btnExport, BorderLayout.SOUTH);

//         btnExport.addActionListener(e -> {
//             if (cmbSections.getSelectedItem() == null) return;

//             String item = cmbSections.getSelectedItem().toString();
//             int sectionId = Integer.parseInt(item.split(" ")[0]);

//             boolean ok = service.exportSectionGradesToCsv(this, sectionId);

//             JOptionPane.showMessageDialog(
//                     this,
//                     ok ? "CSV Exported Successfully!" : "Export Failed!"
//             );
//         });
//     }
// }

package edu.univ.erp.ui.instructor;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.InstructorService;

import javax.swing.*;
import java.awt.*;

public class ExportGradesPanel extends JPanel {

    private final InstructorService service = new InstructorService();

    public ExportGradesPanel() {

        // ===== RBAC CHECK =====
        if (!AccessControl.requireRole("INSTRUCTOR")) {
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER),
                    BorderLayout.CENTER);
            return;
        }

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("Export Grades (CSV)", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // ===== WRAPPER CARD =====
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Color.WHITE);
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        add(wrapper, BorderLayout.CENTER);

        // ===== TOP SECTION SELECTOR =====
        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        top.setBackground(Color.WHITE);

        JLabel lblSelect = new JLabel("Select Section:");
        lblSelect.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JComboBox<String> cmbSections = new JComboBox<>();
        cmbSections.setPreferredSize(new Dimension(260, 32));
        cmbSections.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        int instructorId = SessionManager.getUserId();
        service.getSectionsForInstructor(instructorId)
                .forEach(s -> cmbSections.addItem(s[0] + " - " + s[1] + " (" + s[2] + ")"));

        top.add(lblSelect);
        top.add(cmbSections);

        wrapper.add(top, BorderLayout.NORTH);

        // ===== EXPORT BUTTON =====
        JButton btnExport = new JButton("Export CSV");
        btnExport.setPreferredSize(new Dimension(180, 38));
        btnExport.setBackground(new Color(33, 150, 243));
        btnExport.setForeground(Color.WHITE);
        btnExport.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnExport.setFocusPainted(false);

        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        bottom.add(btnExport);

        wrapper.add(bottom, BorderLayout.SOUTH);

        // ===== ACTION =====
        btnExport.addActionListener(e -> {

            if (cmbSections.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this,
                        "Please select a section!",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String selected = cmbSections.getSelectedItem().toString();
            int sectionId = Integer.parseInt(selected.split(" ")[0]);

            boolean ok = service.exportSectionGradesToCsv(this, sectionId);

            JOptionPane.showMessageDialog(
                    this,
                    ok ? "✔ CSV Exported Successfully!" : "❌ Export Failed!",
                    ok ? "Success" : "Error",
                    ok ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE
            );
        });
    }
}
