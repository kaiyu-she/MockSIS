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
        c1 = new Course("c1");
        c2 = new Course("c2");
        s1 = new Student("s1", 1);
        s2 = new Student("s2", 2);
    }

    @Test
    void testConstructor() {
        assertTrue(sis.getStudents().isEmpty());
        assertTrue(sis.getCourses().isEmpty());
        assertFalse(sis.hasStudentID(1));
        assertFalse(sis.hasCourseByName("c1"));
        assertNull(sis.getStudentbyID(1));
        assertNull(sis.getCourseByName(""));
    }
    
    @Test
    void testAddCourse() {
        sis.addCourse(c1);
        assertEquals(1, sis.getCourses().size());
        assertEquals(c1, sis.getCourses().get(0));
        assertTrue(sis.hasCourseByName(c1.getName()));
        assertEquals(c1, sis.getCourseByName(c1.getName()));

        sis.addCourse(c2);
        assertEquals(2, sis.getCourses().size());
        assertEquals(c2, sis.getCourses().get(1));
        assertTrue(sis.hasCourseByName(c2.getName()));
        assertEquals(c2, sis.getCourseByName(c2.getName()));

    }
    
    @Test
    void testAddStudent() {
        sis.addStudent(s1);
        assertEquals(1, sis.getStudents().size());
        assertEquals(s1, sis.getStudents().get(0));
        assertTrue(sis.getStudentCourses(s1).isEmpty());
        assertTrue(sis.hasStudentID(s1.getId()));
        assertEquals(s1, sis.getStudentbyID(s1.getId()));

        sis.addStudent(s2);
        assertEquals(2, sis.getStudents().size());
        assertEquals(s2, sis.getStudents().get(1));
        assertTrue(sis.getStudentCourses(s2).isEmpty());
        assertTrue(sis.hasStudentID(s2.getId()));
        assertEquals(s2, sis.getStudentbyID(s2.getId()));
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
