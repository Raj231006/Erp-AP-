package edu.univ.erp.util;

import edu.univ.erp.data.GradeDAO;
import edu.univ.erp.service.StudentService;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.util.List;

/**
 * Exports section grades (per student & component) to CSV,
 * including final letter grade + GPA points.
 */
public class CSVExporter {

    private final GradeDAO gradeDAO = new GradeDAO();
    private final StudentService studentService = new StudentService();

    public boolean exportSectionGradesToCsv(Component parent, int sectionId) {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Export Section Grades to CSV");

            if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION)
                return false;

            FileWriter fw = new FileWriter(chooser.getSelectedFile());

            // HEADER
            fw.write("Student,Component,Score,Weight,FinalGrade,GPA_Points,Credits\n");

            // All grade rows for section
            List<String[]> rows = gradeDAO.getAllGradesForSection(sectionId);

            for (String[] row : rows) {

                String finalGrade = row[4];
                double points = studentService.getPointsForGrade(finalGrade);

                fw.write(
                        String.join(",", row)
                                + "," + points
                                + "," + row[5]  // credits from DAO
                                + "\n"
                );
            }

            fw.close();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

