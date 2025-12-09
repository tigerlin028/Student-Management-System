package roles;

import java.util.ArrayList;
import java.util.List;

import courses.Course;

/**
 * Represents a professor in the student management system.
 * A professor can view the courses they teach and see enrolled students.

 */
public class Professor extends User {

    /** The list of courses taught by this professor. */
    private List<Course> coursesTaught;

    /**
     * Constructs a new Professor object.
     *
     * @param id       professor ID
     * @param name     professor name
     * @param username login username
     * @param password login password
     */
    public Professor(String id, String name, String username, String password) {
        super(id, name, username, password);
        this.coursesTaught = new ArrayList<>();
    }

    /**
     * Adds a course that this professor teaches.
     *
     * @param course the course to add
     */
    public void addCourse(Course course) {
        coursesTaught.add(course);
    }

    /**
     * Returns all courses taught by this professor.
     *
     * @return list of Course objects
     */
    public List<Course> getCoursesTaught() {
        return coursesTaught;
    }

    @Override
    public String toString() {
        return "Professor: " + name + " (ID: " + id + ")";
    }
}
