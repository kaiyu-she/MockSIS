package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AssignmentTest {
    private Assignment assignment;
    
    private Student st1;
    private Student st2;
    private Student st3;
    private AssignmentGrade as1;
    private AssignmentGrade as2;
    private AssignmentGrade as3;

    private double initMaxPoints = 20.0;

    @BeforeEach
    void runBefore() {
        assignment = new Assignment("test", initMaxPoints, 30.0);

        st1 = new Student("John", 1);
        st2 = new Student("Mary", 2);
        st3 = new Student("Bob", 3);
        as1 = new AssignmentGrade(st1, initMaxPoints - 1.0, initMaxPoints);
        as2 = new AssignmentGrade(st2, initMaxPoints - 3.0, initMaxPoints);
        as3 = new AssignmentGrade(st3, initMaxPoints / 2.0, initMaxPoints);
    }

    @Test
    void testConstructor() {
        assertEquals("test", assignment.getName());
        assertEquals(20.0, assignment.getMaxAttainablePoints());
        assertEquals(30.0, assignment.getWeight());
        assertEquals(0.0, assignment.getAvgGrade());
        assertNull(assignment.getStudentGrade(st1));
    }

    @Test
    void testAddGradeOne() {
        assignment.addGrade(as1);
        assignment.addGrade(as1);
        assertEquals(1, assignment.getGrades().size());
        assertTrue(assignment.hasStudentGrade(st1));
        assertFalse(assignment.hasStudentGrade(st2));

        assertEquals(as1.getGrade(), assignment.getMaxGrade());
        assertEquals(as1.getGrade(), assignment.getAvgGrade());
        assertEquals(as1, assignment.getStudentGrade(st1));
    }

    @Test
    void testAddGradeTwo() {
        assignment.addGrade(as1);
        assignment.addGrade(as2);

        assertEquals(2, assignment.getGrades().size());
        assertTrue(assignment.hasStudentGrade(st1));
        assertTrue(assignment.hasStudentGrade(st2));
        assertFalse(assignment.hasStudentGrade(st3));

        assertEquals(as1.getGrade(), assignment.getMaxGrade());
        assertEquals((as1.getGrade() + as2.getGrade()) / 2, assignment.getAvgGrade());
        
        assertEquals(as1, assignment.getStudentGrade(st1));
        assertEquals(as2, assignment.getStudentGrade(st2));
    }
}
