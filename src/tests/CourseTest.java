package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import courses.Course;
import roles.Student;

public class CourseTest {

    private Course c1;
    private Course c2;
    private Student stu;

    @BeforeEach
    public void setUp() {
        c1 = new Course("CIT590", "PLT", "Brandon", "MW", "16:30", "18:00", 110);
        c2 = new Course("CIT591", "Java", "Anne", "MW", "17:00", "18:30", 80); // time conflict
        stu = new Student("001", "Alice", "alice", "pass");
    }

    @Test
    public void testAddStudent() {
        c1.addStudent(stu);
        assertEquals(1, c1.getEnrolledStudents().size());
    }

    @Test
    public void testRemoveStudent() {
        c1.addStudent(stu);
        c1.removeStudent(stu);
        assertEquals(0, c1.getEnrolledStudents().size());
    }

    @Test
    public void testTimeConflict() {
        assertTrue(c1.hasTimeConflict(c2));
    }

    @Test
    public void testNoTimeConflict() {
        Course c3 = new Course("CIT592", "Algo", "David", "TR", "09:00", "10:30", 120);
        assertFalse(c1.hasTimeConflict(c3));
    }
}
