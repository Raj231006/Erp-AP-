package edu.univ.erp.domain;

public class Section {
    private int sectionId;
    private int courseId;
    private Integer instructorId; // nullable
    private String dayTime;
    private String room;
    private Integer capacity;
    private String semester;
    private Integer year;
    private java.time.LocalDate dropDeadline;

    public Section() {}

    // getters / setters
    public int getSectionId() { return sectionId; }
    public void setSectionId(int sectionId) { this.sectionId = sectionId; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public Integer getInstructorId() { return instructorId; }
    public void setInstructorId(Integer instructorId) { this.instructorId = instructorId; }

    public String getDayTime() { return dayTime; }
    public void setDayTime(String dayTime) { this.dayTime = dayTime; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public java.time.LocalDate getDropDeadline() { return dropDeadline; }
    public void setDropDeadline(java.time.LocalDate dropDeadline) { this.dropDeadline = dropDeadline; }
}


