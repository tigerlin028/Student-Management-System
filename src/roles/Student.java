package roles;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import courses.Course;

/**
 * Represents a student in the student management system.
 * A student can enroll in courses, drop courses, and view grades.
 */
public class Student extends User {

    /** List of courses currently enrolled by the student. */
    private List<Course> enrolledCourses;

    /** Map storing grades for completed courses. Key = course ID, Value = grade. */
    private HashMap<String, String> grades;

    /**
     * Constructs a new Student object.
     *
     * @param id       the student ID
     * @param name     the student's name
     * @param username the login username
     * @param password the login password
     */
    public Student(String id, String name, String username, String password) {
        super(id, name, username, password);
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();
    }

    /**
     * Adds a grade entry for the student.
     *
     * @param courseId the course ID
     * @param grade    the letter grade
     */
    public void addGrade(String courseId, String grade) {
        grades.put(courseId, grade);
    }

    /**
     * Returns all grades of this student.
     *
     * @return a map of course IDs to letter grades
     */
    public HashMap<String, String> getGrades() {
        return grades;
    }

    /**
     * Adds a course to the student's schedule.
     * Controller layer should check:
     * - whether course exists
     * - whether student already enrolled
     * - whether time conflict exists
     * - whether capacity is full
     *
     * @param course the course to add
     */
    public void addCourse(Course course) {
        enrolledCourses.add(course);
    }

    /**
     * Removes a course from the student's list.
     *
     * @param course the course to drop
     */
    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
    }

    /**
     * Checks whether the student is already enrolled in a given course.
     *
     * @param courseId the course ID
     * @return true if already enrolled, false otherwise
     */
    public boolean hasCourse(String courseId) {
        for (Course c : enrolledCourses) {
            if (c.getCourseId().equals(courseId)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the list of currently enrolled courses.
     *
     * @return list of Course objects
     */
    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    @Override
    public String toString() {
        return "Student: " + name + " (ID: " + id + ")";
    }
}
