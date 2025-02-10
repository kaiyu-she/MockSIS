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
        assertEquals(9.0, ag.getGrade());
    }
    
    @Test
    void testGetRelativeGrade() {
        assertEquals(9.0/10.0, ag.getRelativeGrade());
    }

    @Test
    void testGetPercentGrade() {
        assertEquals(90, ag.getPercentGrade());
    }

    @Test
    void testGetPercentGradeRoundUp() {
        ag.setGrade(4.35);
        assertEquals(44, ag.getPercentGrade());
    }

    @Test
    void testGetPercentGradeRoundDown() {
        ag.setGrade(5.64);
        assertEquals(56, ag.getPercentGrade());

        ag.setMaxGrade(9.0);
        ag.setGrade(4.0);
        assertEquals(44, ag.getPercentGrade());
    }

    @Test
    void testGetLetterGrade() {
        assertEquals("A", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeMax() {
        ag.setGrade(13.0);
        assertEquals("A", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeMin() {
        ag.setGrade(0.0);
        assertEquals("F", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeA() {
        ag.setGrade(10.0);
        assertEquals("A", ag.getLetterGrade());

        ag.setGrade(9.2);
        assertEquals("A", ag.getLetterGrade());

        ag.setGrade(8.6);
        assertEquals("A", ag.getLetterGrade());
    }
    
    @Test
    void testGetLetterGradeB() {
        ag.setGrade(8.5);
        assertEquals("B", ag.getLetterGrade());

        ag.setGrade(8.0);
        assertEquals("B", ag.getLetterGrade());

        ag.setGrade(7.3);
        assertEquals("B", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeCPlus() {
        ag.setGrade(7.2);
        assertEquals("C+", ag.getLetterGrade());

        ag.setGrade(6.9);
        assertEquals("C+", ag.getLetterGrade());

        ag.setGrade(6.7);
        assertEquals("C+", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeC() {
        ag.setGrade(6.6);
        assertEquals("C", ag.getLetterGrade());

        ag.setGrade(6.3);
        assertEquals("C", ag.getLetterGrade());

        ag.setGrade(6.0);
        assertEquals("C", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeCMinus() {
        ag.setGrade(5.9);
        assertEquals("C-", ag.getLetterGrade());

        ag.setGrade(5.5);
        assertEquals("C-", ag.getLetterGrade());

        ag.setGrade(5.0);
        assertEquals("C-", ag.getLetterGrade());
    }

    @Test
    void testGetLetterGradeF() {
        ag.setGrade(4.9);
        assertEquals("F", ag.getLetterGrade());

        ag.setGrade(3.0);
        assertEquals("F", ag.getLetterGrade());

        ag.setGrade(0.0);
        assertEquals("F", ag.getLetterGrade());
    }
}
