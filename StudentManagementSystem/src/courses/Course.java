package courses;

import java.util.ArrayList;
import java.util.List;

import roles.Student;

/**
 * Represents a course in the student management system.
 * Stores information such as schedule, capacity, lecturer, and enrolled students.
 */
public class Course {

    /** Unique course ID, e.g., "CIT590". */
    private String courseId;

    /** Full course name. */
    private String courseName;

    /** Lecturer name for this course. */
    private String lecturerName;

    /** Days on which the course is held, e.g., "MW", "TR". */
    private String days;

    /** Start time, formatted as "HH:MM". */
    private String startTime;

    /** End time, formatted as "HH:MM". */
    private String endTime;

    /** Maximum number of students allowed. */
    private int capacity;

    /** List of enrolled students. */
    private List<Student> enrolledStudents;

    /**
     * Constructs a new Course object.
     *
     * @param courseId     course ID
     * @param courseName   course name
     * @param lecturerName professor's name
     * @param days         meeting days (e.g., "MW")
     * @param startTime    start time ("HH:MM")
     * @param endTime      end time ("HH:MM")
     * @param capacity     maximum number of students
     */
    public Course(String courseId, String courseName, String lecturerName, 
                  String days, String startTime, String endTime, int capacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.lecturerName = lecturerName;
        this.days = days;
        this.startTime = startTime;
        this.endTime = endTime;
        this.capacity = capacity;
        this.enrolledStudents = new ArrayList<>();
    }

    // ===================== Core Getters =====================

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getLecturerName() {
        return lecturerName;
    }

    public String getDays() {
        return days;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public int getCapacity() {
        return capacity;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    // ===================== Student Management =====================

    /**
     * Adds a student to this course.
     * Controller should check capacity before calling this.
     *
     * @param student the student to add
     */
    public void addStudent(Student student) {
        enrolledStudents.add(student);
    }

    /**
     * Removes a student from this course.
     *
     * @param student the student to remove
     */
    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    // ===================== Time Conflict Detection =====================

    /**
     * Determines if this course has a time conflict with another course.
     * Conflict happens when:
     * 1. Days overlap (e.g., both have 'M' or both have 'W')
     * 2. Time ranges overlap
     *
     * @param other the other course to compare with
     * @return true if time conflict exists, false otherwise
     */
    public boolean hasTimeConflict(Course other) {

        // ----- 1. Check if days overlap -----
        if (!daysOverlap(this.days, other.days)) {
            return false;
        }

        // ----- 2. Convert time to minutes for comparison -----
        int startA = toMinutes(this.startTime);
        int endA = toMinutes(this.endTime);
        int startB = toMinutes(other.startTime);
        int endB = toMinutes(other.endTime);

        // Time conflict if time intervals overlap
        return (startA < endB && startB < endA);
    }

    /**
     * Converts time string "HH:MM" into total minutes.
     */
    private int toMinutes(String t) {
        String[] parts = t.split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }

    /**
     * Checks if two days strings overlap.
     * Example:
     * "MW" and "WF" → overlap because both have 'W'
     */
    private boolean daysOverlap(String a, String b) {
        for (char c : a.toCharArray()) {
            if (b.indexOf(c) != -1) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return courseId + " | " + courseName + " | " + days + " " + startTime + "-" + endTime +
               ", capacity: " + capacity + ", students: " + enrolledStudents.size() + ", lecturer: " + lecturerName;
    }
}
