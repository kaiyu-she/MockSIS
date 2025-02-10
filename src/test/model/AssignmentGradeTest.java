package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AssignmentGradeTest {
    private AssignmentGrade ag;
    private Student student;

    @BeforeEach
    void runBefore() {
        student = new Student("John Doe", 10245);
        ag = new AssignmentGrade(student, 9.0, 10.0);
    }

    @Test
    void testConstructor() {
        assertEquals(student, ag.getStudent());
        assertEquals(9.0, ag.getPoints());
    }
    
    @Test
    void testGetGrade() {
        assertEquals(9.0/10.0, ag.getGrade());
    }

    @Test
    void testGetPercentGrade() {
        assertEquals(90, ag.getPercentGrade());
    }

    @Test
    void testGetPercentGradeRoundUp() {
        ag.setPoints(4.36);
        assertEquals(44, ag.getPercentGrade());
    }

    @Test
    void testGetPercentGradeRoundDown() {
        ag.setPoints(5.64);
        assertEquals(56, ag.getPercentGrade());

        ag.setMaxPoints(9.0);
        ag.setPoints(4.0);
        assertEquals(44, ag.getPercentGrade());
    }

    @Test
    void testGetLetterGrade() {
        assertEquals("A", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeMax() {
        ag.setPoints(10.0);
        assertEquals("A", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeMin() {
        ag.setPoints(0.0);
        assertEquals("F", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeA() {
        ag.setPoints(10.0);
        assertEquals("A", ag.getLetterGrade());

        ag.setPoints(9.2);
        assertEquals("A", ag.getLetterGrade());

        ag.setPoints(8.6);
        assertEquals("A", ag.getLetterGrade());
    }
    
    @Test
    void testGetLetterGradeB() {
        ag.setPoints(8.5);
        assertEquals(85, ag.getPercentGrade());
        assertEquals("B", ag.getLetterGrade());

        ag.setPoints(8.0);
        assertEquals("B", ag.getLetterGrade());

        ag.setPoints(7.3);
        assertEquals("B", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeCPlus() {
        ag.setPoints(7.2);
        assertEquals("C+", ag.getLetterGrade());

        ag.setPoints(6.9);
        assertEquals("C+", ag.getLetterGrade());

        ag.setPoints(6.7);
        assertEquals("C+", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeC() {
        ag.setPoints(6.6);
        assertEquals("C", ag.getLetterGrade());

        ag.setPoints(6.3);
        assertEquals("C", ag.getLetterGrade());

        ag.setPoints(6.0);
        assertEquals("C", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeCMinus() {
        ag.setPoints(5.9);
        assertEquals("C-", ag.getLetterGrade());

        ag.setPoints(5.5);
        assertEquals("C-", ag.getLetterGrade());

        ag.setPoints(5.0);
        assertEquals("C-", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeF() {
        ag.setPoints(4.9);
        assertEquals("F", ag.getLetterGrade());

        ag.setPoints(3.0);
        assertEquals("F", ag.getLetterGrade());

        ag.setPoints(0.0);
        assertEquals("F", ag.getLetterGrade());
    }
}
