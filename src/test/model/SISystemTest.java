package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SISystemTest {
    private SISystem sis;
    private Course c1;
    private Course c2;
    private Student s1;
    private Student s2;

    @BeforeEach
    void runBefore() {
        sis = new SISystem();
        c1 = new Course("c1", 8);
        c2 = new Course("c2", 12);
        s1 = new Student("s1", 1);
        s2 = new Student("s2", 2);
    }

    @Test
    void testConstructor() {
        assertTrue(sis.getStudents().isEmpty());
        assertTrue(sis.getCourses().isEmpty());
    }
    
    @Test
    void testAddCourse() {
        sis.addCourse(c1);
        assertEquals(1, sis.getCourses().size());
        assertEquals(c1, sis.getCourses().get(0));

        sis.addCourse(c2);
        assertEquals(2, sis.getCourses().size());
        assertEquals(c2, sis.getCourses().get(1));
    }
    
    @Test
    void testAddStudent() {
        sis.addStudent(s1);
        assertEquals(1, sis.getStudents().size());
        assertEquals(s1, sis.getStudents().get(0));
        assertTrue(sis.getStudentCourses(s1).isEmpty());

        sis.addStudent(s2);
        assertEquals(2, sis.getStudents().size());
        assertEquals(s2, sis.getStudents().get(1));
        assertTrue(sis.getStudentCourses(s2).isEmpty());
    }

    @Test
    void testAddStudentWithCourse() {
        sis.addCourse(c1);
        sis.addCourse(c2);
        sis.addStudent(s1);
        sis.addStudent(s2);
        c1.addStudent(s1);
        c1.addStudent(s2);
        c2.addStudent(s2);

        assertEquals(1, sis.getStudentCourses(s1).size());
        assertEquals(c1, sis.getStudentCourses(s1).get(0));

        assertEquals(2, sis.getStudentCourses(s2).size());
        assertEquals(c1, sis.getStudentCourses(s2).get(0));
        assertEquals(c2, sis.getStudentCourses(s2).get(1));
    }
}
