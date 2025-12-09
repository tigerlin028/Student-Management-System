package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import roles.Student;
import courses.Course;

public class StudentTest {

    private Student stu;
    private Course c1;
    private Course c2;

    @BeforeEach
    public void setUp() {
        stu = new Student("001", "Alice", "alice", "pass");
        c1 = new Course("CIT590", "PLT", "Brandon", "MW", "16:30", "18:00", 110);
        c2 = new Course("CIT591", "Java", "Anne", "TR", "14:00", "15:30", 80);
    }

    @Test
    public void testAddCourse() {
        stu.addCourse(c1);
        assertTrue(stu.hasCourse("CIT590"));
        assertEquals(1, stu.getEnrolledCourses().size());
    }

    @Test
    public void testDropCourse() {
        stu.addCourse(c1);
        stu.dropCourse(c1);
        assertFalse(stu.hasCourse("CIT590"));
    }

    @Test
    public void testHasCourse() {
        assertFalse(stu.hasCourse("CIT590"));
        stu.addCourse(c1);
        assertTrue(stu.hasCourse("CIT590"));
    }

    @Test
    public void testGradeInsertion() {
        stu.getGrades().put("CIT590", "A");
        assertEquals("A", stu.getGrades().get("CIT590"));
    }
}
