// package edu.univ.erp.ui.instructor;

// import edu.univ.erp.access.AccessControl;
// import edu.univ.erp.auth.SessionManager;
// import edu.univ.erp.service.InstructorService;

// import javax.swing.*;
// import java.awt.*;
// import java.util.List;

// public class ClassStatsPanel extends JPanel {

//     private final InstructorService service = new InstructorService();

//     public ClassStatsPanel() {

//         if (!AccessControl.requireRole("INSTRUCTOR")) {
//             setLayout(new BorderLayout());
//             add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER), BorderLayout.CENTER);
//             return;
//         }

//         setLayout(new BorderLayout());

//         int instructorId = SessionManager.getUserId();

//         JComboBox<String> cmbSections = new JComboBox<>();
//         service.getSectionsForInstructor(instructorId)
//                 .forEach(s -> cmbSections.addItem(s[0] + " - " + s[1] + " (" + s[2] + ")"));

//         JButton btnLoad = new JButton("Load Stats");

//         JPanel top = new JPanel();
//         top.add(new JLabel("Select Section:"));
//         top.add(cmbSections);
//         top.add(btnLoad);

//         add(top, BorderLayout.NORTH);

//         JLabel lblAverage = new JLabel("Average: -", SwingConstants.CENTER);
//         JLabel lblHighest = new JLabel("Highest: -", SwingConstants.CENTER);
//         JLabel lblLowest = new JLabel("Lowest: -", SwingConstants.CENTER);

//         lblAverage.setFont(new Font("Arial", Font.BOLD, 16));
//         lblHighest.setFont(new Font("Arial", Font.BOLD, 16));
//         lblLowest.setFont(new Font("Arial", Font.BOLD, 16));

//         JPanel center = new JPanel(new GridLayout(3, 1, 5, 5));
//         center.add(lblAverage);
//         center.add(lblHighest);
//         center.add(lblLowest);

//         add(center, BorderLayout.CENTER);

//         btnLoad.addActionListener(e -> {
//             if (cmbSections.getSelectedItem() == null) return;
//             int sectionId = Integer.parseInt(cmbSections.getSelectedItem().toString().split(" ")[0]);

//             List<Double> scores = service.getFinalScores(sectionId);

//             if (scores == null || scores.isEmpty()) {
//                 JOptionPane.showMessageDialog(this, "No grades available yet!");
//                 return;
//             }

//             double avg = scores.stream().mapToDouble(d -> d).average().orElse(0);
//             double high = scores.stream().mapToDouble(d -> d).max().orElse(0);
//             double low = scores.stream().mapToDouble(d -> d).min().orElse(0);

//             lblAverage.setText("Average Score: " + String.format("%.2f", avg));
//             lblHighest.setText("Highest Score: " + String.format("%.2f", high));
//             lblLowest.setText("Lowest Score: " + String.format("%.2f", low));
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

public class ClassStatsPanel extends JPanel {

    private final InstructorService service = new InstructorService();

    public ClassStatsPanel() {

        if (!AccessControl.requireRole("INSTRUCTOR")) {
            setLayout(new BorderLayout());
            add(new JLabel("Access Denied! Instructors only.", SwingConstants.CENTER), BorderLayout.CENTER);
            return;
        }

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        int instructorId = SessionManager.getUserId();

        // ===== HEADER =====
        JLabel header = new JLabel("Class Statistics", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(header, BorderLayout.NORTH);

        // ===== WRAPPER CARD =====
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Color.WHITE);
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        add(wrapper, BorderLayout.CENTER);

        // ===== TOP SECTION =====
        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        top.setBackground(Color.WHITE);

        JComboBox<String> cmbSections = new JComboBox<>();
        cmbSections.setPreferredSize(new Dimension(260, 30));

        service.getSectionsForInstructor(instructorId)
                .forEach(s -> cmbSections.addItem(s[0] + " - " + s[1] + " (" + s[2] + ")"));

        JButton btnLoad = new JButton("Load Stats");
        btnLoad.setBackground(new Color(33, 150, 243));
        btnLoad.setForeground(Color.WHITE);
        btnLoad.setFocusPainted(false);
        btnLoad.setPreferredSize(new Dimension(120, 32));

        top.add(new JLabel("Select Section:"));
        top.add(cmbSections);
        top.add(btnLoad);

        wrapper.add(top, BorderLayout.NORTH);

        // ===== STAT LABELS =====
        JLabel lblAverage = new JLabel("Average: -", SwingConstants.CENTER);
        JLabel lblHighest = new JLabel("Highest: -", SwingConstants.CENTER);
        JLabel lblLowest = new JLabel("Lowest: -", SwingConstants.CENTER);

        Font statFont = new Font("Segoe UI", Font.BOLD, 18);
        lblAverage.setFont(statFont);
        lblHighest.setFont(statFont);
        lblLowest.setFont(statFont);

        lblAverage.setForeground(new Color(0, 102, 204));
        lblHighest.setForeground(new Color(0, 153, 76));
        lblLowest.setForeground(new Color(204, 51, 0));

        JPanel statsPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        statsPanel.setBackground(Color.WHITE);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        statsPanel.add(lblAverage);
        statsPanel.add(lblHighest);
        statsPanel.add(lblLowest);

        wrapper.add(statsPanel, BorderLayout.CENTER);

        // ===== ACTION =====
        btnLoad.addActionListener(e -> {
            if (cmbSections.getSelectedItem() == null) return;

            int sectionId = Integer.parseInt(cmbSections.getSelectedItem().toString().split(" ")[0]);

            List<Double> scores = service.getFinalScores(sectionId);

            if (scores == null || scores.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No grades available yet!");
                return;
            }

            double avg = scores.stream().mapToDouble(d -> d).average().orElse(0);
            double high = scores.stream().mapToDouble(d -> d).max().orElse(0);
            double low = scores.stream().mapToDouble(d -> d).min().orElse(0);

            lblAverage.setText("Average Score: " + String.format("%.2f", avg));
            lblHighest.setText("Highest Score: " + String.format("%.2f", high));
            lblLowest.setText("Lowest Score: " + String.format("%.2f", low));
        });
    }
}
