// package edu.univ.erp.ui.instructor;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.InstructorService;

// import javax.swing.*;
// import java.awt.*;
// import java.util.List;

// public class ComputeFinalGradesPanel extends JPanel {

//     private final InstructorService service = new InstructorService();

//     public ComputeFinalGradesPanel() {

//         if (!AccessControl.requireRole("INSTRUCTOR")) {
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER), BorderLayout.CENTER);
//             return;
//         }

//         setLayout(new BorderLayout());

//         JLabel lblSelect = new JLabel("Select Section to Compute Final Grades:");
//         JComboBox<String> cmbSections = new JComboBox<>();

//         int instructorId = SessionManager.getUserId();
//         List<String[]> sections = service.getSectionsForInstructor(instructorId);
//         for (String[] s : sections) {
//             cmbSections.addItem(s[0] + " - " + s[1] + " (" + s[2] + ")");
//         }

//         JButton btnCompute = new JButton("Compute Final Grades");
//         JLabel lblMsg = new JLabel("", SwingConstants.CENTER);

//         JPanel top = new JPanel(new GridLayout(2, 1, 5, 5));
//         top.add(lblSelect);
//         top.add(cmbSections);

//         add(top, BorderLayout.NORTH);
//         add(btnCompute, BorderLayout.CENTER);
//         add(lblMsg, BorderLayout.SOUTH);

//         btnCompute.addActionListener(e -> {
//             if (cmbSections.getSelectedItem() == null) {
//                 lblMsg.setText("No section selected!");
//                 return;
//             }

//             int sectionId = Integer.parseInt(cmbSections.getSelectedItem().toString().split(" ")[0]);

//             int confirm = JOptionPane.showConfirmDialog(
//                     this,
//                     "Compute final grades for Section ID: " + sectionId + "?",
//                     "Confirm",
//                     JOptionPane.YES_NO_OPTION
//             );

//             if (confirm != JOptionPane.YES_OPTION) return;

//             // Service handles maintenance check
//             service.computeFinalGrades(sectionId);

//             lblMsg.setText("Final grades computed successfully!");
//         });
//     }
// }


package edu.univ.erp.ui.instructor;

import edu.univ.erp.access.AccessControl;
import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.InstructorService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ComputeFinalGradesPanel extends JPanel {

    private final InstructorService service = new InstructorService();

    public ComputeFinalGradesPanel() {

        // Role check
        if (!AccessControl.requireRole("INSTRUCTOR")) {
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER), BorderLayout.CENTER);
            return;
        }

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ===== HEADER =====
        JLabel header = new JLabel("Compute Final Grades", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // ===== WRAPPER CARD =====
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Color.WHITE);
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        add(wrapper, BorderLayout.CENTER);

        // ===== SELECT SECTION AREA =====
        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        selectionPanel.setBackground(Color.WHITE);

        JLabel lblSelect = new JLabel("Select Section:");
        lblSelect.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JComboBox<String> cmbSections = new JComboBox<>();
        cmbSections.setPreferredSize(new Dimension(260, 30));

        int instructorId = SessionManager.getUserId();
        List<String[]> sections = service.getSectionsForInstructor(instructorId);
        for (String[] s : sections) {
            cmbSections.addItem(s[0] + " - " + s[1] + " (" + s[2] + ")");
        }

        selectionPanel.add(lblSelect);
        selectionPanel.add(cmbSections);

        wrapper.add(selectionPanel, BorderLayout.NORTH);

        // ===== BUTTON =====
        JButton btnCompute = new JButton("Compute Final Grades");
        btnCompute.setBackground(new Color(33, 150, 243));
        btnCompute.setForeground(Color.WHITE);
        btnCompute.setFocusPainted(false);
        btnCompute.setPreferredSize(new Dimension(220, 40));
        btnCompute.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(btnCompute);

        wrapper.add(btnPanel, BorderLayout.CENTER);

        // ===== MESSAGE LABEL (Supports Unicode) =====
        JLabel lblMsg = new JLabel("", SwingConstants.CENTER);
        lblMsg.setFont(new Font("Segoe UI Symbol", Font.BOLD, 15));  // IMPORTANT FIX
        lblMsg.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        wrapper.add(lblMsg, BorderLayout.SOUTH);

        // ===== ACTION =====
        btnCompute.addActionListener(e -> {

            if (cmbSections.getSelectedItem() == null) {
                lblMsg.setForeground(Color.RED);
                lblMsg.setText("\u274C No section selected!"); // ❌
                return;
            }

            int sectionId = Integer.parseInt(
                    cmbSections.getSelectedItem().toString().split(" ")[0]
            );

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Compute final grades for Section ID: " + sectionId + "?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) return;

            // Service updates DB
            service.computeFinalGrades(sectionId);

            lblMsg.setForeground(new Color(0, 128, 0)); // green
            lblMsg.setText("\u2714 Final grades computed successfully!"); // ✔
        });
    }
}
