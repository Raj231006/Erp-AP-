package edu.univ.erp.service;

import edu.univ.erp.data.AttendanceDAO;
import edu.univ.erp.data.EnrollmentDAO;
import edu.univ.erp.data.GradeDAO;
import edu.univ.erp.data.SectionDAO;
import edu.univ.erp.util.CSVExporter;
import java.awt.*;
import java.util.List;

/**
 * Service layer for instructor operations.
 * UI panels should call this instead of talking to DAOs directly.
 */
public class InstructorService {

    private final SectionDAO sectionDAO = new SectionDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
    private final GradeDAO gradeDAO = new GradeDAO();
    private final AttendanceDAO attendanceDAO = new AttendanceDAO();
    private final CSVExporter csvExporter = new CSVExporter();

    /** Sections taught by this instructor. */
    public List<String[]> getSectionsForInstructor(int instructorId) {
        return sectionDAO.getSectionsForInstructor(instructorId);
    }

    /** Students enrolled in a section. */
    public List<String[]> getStudentsInSection(int sectionId) {
        return enrollmentDAO.getStudentsInSection(sectionId);
    }

    /** Save / update a grade component. */
    public boolean saveGrade(int enrollmentId, String component, double score, double weight) {
        try {
            gradeDAO.saveOrUpdateGrade(enrollmentId, component, score, weight);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    /** Compute final grades for a section. */
    public void computeFinalGrades(int sectionId) {
        gradeDAO.computeFinalGrades(sectionId);
    }

    /** Final numeric scores (for stats). */
    public List<Double> getFinalScores(int sectionId) {
        return gradeDAO.getFinalScores(sectionId);
    }

    /** Save attendance row. */
    public boolean saveAttendance(int enrollmentId, String date, String status) {
        try {
            attendanceDAO.markAttendance(enrollmentId, date, status);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    /** Export all grades for a section to CSV (opens file chooser). */
    public boolean exportSectionGradesToCsv(Component parent, int sectionId) {
        return csvExporter.exportSectionGradesToCsv(parent, sectionId);
    }
}
