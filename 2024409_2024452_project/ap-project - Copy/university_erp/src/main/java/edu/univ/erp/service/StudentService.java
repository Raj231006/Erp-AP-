package edu.univ.erp.service;

import edu.univ.erp.data.*;
import edu.univ.erp.domain.Course;

import java.util.List;

public class StudentService {

    private final CourseDAO courseDAO = new CourseDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
    private final TimetableDAO timetableDAO = new TimetableDAO();
    private final GradeDAO gradeDAO = new GradeDAO();
    private final AttendanceDAO attendanceDAO = new AttendanceDAO();

    public List<Course> getAllCourses() { return courseDAO.getAllCourses(); }

    public boolean register(int studentId, int sectionId) {
        return enrollmentDAO.register(studentId, sectionId);
    }

    public String canDrop(int studentId, int sectionId) {
        return enrollmentDAO.canDrop(studentId, sectionId);
    }

    public boolean drop(int studentId, int sectionId) {
        return enrollmentDAO.drop(studentId, sectionId);
    }

    public List<String[]> getSchedule(int studentId) {
        return timetableDAO.getStudentSchedule(studentId);
    }

    public List<String[]> getAttendance(int studentId) {
        return attendanceDAO.getAttendanceForStudent(studentId);
    }

    public List<String[]> getGrades(int studentId) {
        return gradeDAO.getGrades(studentId);
    }

    public double getPointsForGrade(String grade) {
        if (grade == null) return 0.0;   // ⭐ IMPORTANT FIX
        return switch (grade) {
            case "A" -> 10;
            case "B" -> 8;
            case "C" -> 6;
            case "D" -> 4;
            default -> 0;
        };
    }

    public double computeGPA(int studentId) {

        var grades = gradeDAO.getGrades(studentId);
        if (grades.isEmpty()) return -1;

        double totalPoints = 0;
        double totalCredits = 0;

        for (String[] row : grades) {

            String letter = row[2];

            // ⭐ FIX #1 — skip if final_grade is NULL or empty
            if (letter == null || letter.isBlank()) continue;

            int credits = Integer.parseInt(row[3]);

            // ⭐ FIX #2 — safe GPA conversion
            double points = getPointsForGrade(letter);

            totalPoints += points * credits;
            totalCredits += credits;
        }

        return (totalCredits == 0) ? -1 : totalPoints / totalCredits;
    }

}
