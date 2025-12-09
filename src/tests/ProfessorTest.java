package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import roles.Professor;
import courses.Course;

public class ProfessorTest {

    private Professor p;
    private Course c1;

    @BeforeEach
    public void setUp() {
        p = new Professor("015", "Brandon", "bob123", "pass");
        c1 = new Course("CIT590", "PLT", "Brandon", "MW", "16:30", "18:00", 110);
    }

    @Test
    public void testAddCourse() {
        p.addCourse(c1);
        assertEquals(1, p.getCoursesTaught().size());
    }

    @Test
    public void testTeachesCourse() {
        p.addCourse(c1);
        boolean teaches = p.getCoursesTaught().stream()
                          .anyMatch(c -> c.getCourseId().equals("CIT590"));
        assertTrue(teaches);
    }
}
