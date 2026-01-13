package edu.univ.erp.service;

import edu.univ.erp.data.CourseDAO;
import edu.univ.erp.data.SectionDAO;
import edu.univ.erp.data.UserDAO;
import edu.univ.erp.data.SettingsDAO;
import edu.univ.erp.domain.Course;

import java.util.List;

public class AdminService {

    private final CourseDAO courseDAO = new CourseDAO();
    private final SectionDAO sectionDAO = new SectionDAO();
    private final UserDAO userDAO = new UserDAO();
    private final SettingsDAO settingsDAO = new SettingsDAO();

    // ===============================
    // COURSE MANAGEMENT
    // ===============================
    public boolean addCourse(String code, String title, int credits) {
        return courseDAO.addCourse(code, title, credits);
    }

    public List<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }

    // ===============================
    // SECTION MANAGEMENT
    // ===============================
    public boolean addSection(int courseId,
                              int instructorId,
                              String dayTime,
                              String room,
                              int capacity,
                              String semester,
                              int year,
                              String dropDeadline) {

        return sectionDAO.addSection(
                courseId, instructorId, dayTime, room, capacity,
                semester, year, dropDeadline
        );
    }

    public List<String[]> getAdminSectionList() {
        return sectionDAO.getAdminSectionList();
    }

    public boolean updateDropDeadline(int sectionId, String deadline) {
        return sectionDAO.updateDropDeadline(sectionId, deadline);
    }

    public boolean assignInstructor(int sectionId, int instructorId) {
        return sectionDAO.assignInstructor(sectionId, instructorId);
    }

    // ===============================
    // USER MANAGEMENT
    // ===============================
    public int addUser(String username, String password, String role) {
        return userDAO.addUser(username, password, role);
    }

    // ===============================
    // MAINTENANCE MODE
    // ===============================
    public boolean setMaintenanceMode(boolean mode) {
        return settingsDAO.setMaintenance(mode);
    }

    public boolean isMaintenanceOn() {
        return settingsDAO.isMaintenanceOn();
    }
}
