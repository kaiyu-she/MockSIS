package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {
    private Course course;
    private WeightedBin b1;
    private WeightedBin b2;
    private Student st1;
    private Student st2;
    private Student st3;
    private Assignment b1as1;
    private Assignment b1as2;
    private Assignment b2as1;
    private Assignment b2as2;
    private AssignmentGrade st1b1ag1;
    private AssignmentGrade st2b1ag1;
    private AssignmentGrade st3b1ag1;
    private AssignmentGrade st1b1ag2;
    private AssignmentGrade st2b1ag2;
    private AssignmentGrade st2b2ag1;
    private AssignmentGrade st3b2ag1;
    private AssignmentGrade st1b2ag2;

    @BeforeEach
    void runBefore() {
        course = new Course("course");
        b1 = new WeightedBin("b1", 30.0);
        b2 = new WeightedBin("b2", 40.0);
        st1 = new Student("st1", 1);
        st2 = new Student("st2", 2);
        st3 = new Student("st3", 3);
        b1as1 = new Assignment("b1as1", 10.0, 30.0);
        b1as2 = new Assignment("b1as2", 20.0, 15.0);
        b2as1 = new Assignment("b2as1", 15.0, 6.0);
        b2as2 = new Assignment("b2as2", 5.0, 12.0);

        st1b1ag1 = new AssignmentGrade(st1, b1as1.getMaxAttainablePoints(), b1as1.getMaxAttainablePoints());
        st2b1ag1 = new AssignmentGrade(st2, b1as1.getMaxAttainablePoints() * 0.86, b1as1.getMaxAttainablePoints());
        st3b1ag1 = new AssignmentGrade(st3, b1as1.getMaxAttainablePoints() * 0.73, b1as1.getMaxAttainablePoints());
        st1b1ag2 = new AssignmentGrade(st1, b1as2.getMaxAttainablePoints() * 0.67, b1as2.getMaxAttainablePoints());
        st2b1ag2 = new AssignmentGrade(st2, b1as2.getMaxAttainablePoints() * 0.60, b1as2.getMaxAttainablePoints());
        st2b2ag1 = new AssignmentGrade(st2, b2as1.getMaxAttainablePoints() * 0.50, b2as1.getMaxAttainablePoints());
        st3b2ag1 = new AssignmentGrade(st3, b2as1.getMaxAttainablePoints() * 0.40, b2as1.getMaxAttainablePoints());
        st1b2ag2 = new AssignmentGrade(st1, 0.0, b2as2.getMaxAttainablePoints());
    }

    private void addGrades() {
        b1as1.addGrade(st1b1ag1);
        b1as1.addGrade(st2b1ag1);
        b1as1.addGrade(st3b1ag1);
        b1as2.addGrade(st1b1ag2);
        b1as2.addGrade(st2b1ag2);
        b1as2.addGrade(st2b1ag1);
        b2as1.addGrade(st2b2ag1);
        b2as1.addGrade(st3b2ag1);
        b2as2.addGrade(st1b2ag2);
    }

    private void addStudents() {
        course.addStudent(st1);
        course.addStudent(st2);
        course.addStudent(st3);
    }

    @Test
    void testConstructor() {
        assertEquals("course", course.getName());
        assertEquals("course", course.toString());
        assertTrue(course.getStudents().isEmpty());
        assertFalse(course.isStudentInCourse(st1));
        assertTrue(course.getBins().isEmpty());
        assertEquals(0.0, course.getAvgGrade());
        assertEquals(0.0, course.getStudentGrade(st1));
        assertFalse(course.hasBinByName("b1"));
        assertNull(course.getBinByName("b1"));
    }

    @Test
    void testAddStudentOne() {
        course.addStudent(st1);
        assertEquals(1, course.getStudents().size());
        assertEquals(st1, course.getStudents().get(0));
        course.addStudent(st1);
        assertEquals(1, course.getStudents().size());
    }

    @Test
    void testAddStudents() {
        addStudents();
        assertEquals(3, course.getStudents().size());
        assertEquals(st1, course.getStudents().get(0));
        assertEquals(st2, course.getStudents().get(1));
        assertEquals(st3, course.getStudents().get(2));
    }

    @Test
    void testRemoveBin() {
        course.addBin(b1);
        course.addBin(b2);
        assertEquals(2, course.getBins().size());
        assertEquals(b1, course.getBins().get(0));
        assertEquals(b2, course.getBins().get(1));
        
        course.removeBin(b1);
        assertEquals(1, course.getBins().size());
        assertEquals(b2, course.getBins().get(0));
    }

    @Test
    void testAddBinOne() {
        course.addBin(b1);
        assertEquals(1, course.getBins().size());
        assertEquals(b1, course.getBins().get(0));
        assertTrue(course.hasBinByName(b1.getName()));
        assertEquals(b1, course.getBinByName(b1.getName()));
    }

    @Test
    void testAddBinTwo() {
        course.addBin(b1);
        course.addBin(b2);
        assertEquals(2, course.getBins().size());
        assertEquals(b1, course.getBins().get(0));
        assertEquals(b2, course.getBins().get(1));
        assertTrue(course.hasBinByName(b1.getName()));
        assertEquals(b1, course.getBinByName(b1.getName()));
        assertTrue(course.hasBinByName(b2.getName()));
        assertEquals(b2, course.getBinByName(b2.getName()));
    }

    @Test
    void testAddBinOneWithAssignments() {
        addStudents();
        addGrades();
        course.addBin(b1);
        b1.addAssignment(b1as1);
        b1.addAssignment(b1as2);

        double average = (b1as1.getWeight() * b1as1.getAvgGrade() + b1as2.getWeight() * b1as2.getAvgGrade())
                / (b1as1.getWeight() + b1as2.getWeight());
        assertEquals(b1.getAvgGrade(), course.getAvgGrade());
        assertEquals((int)(average * 100 + 0.5), course.getAvgPercentGrade());

        assertEquals(b1.getStudentGrade(st1), course.getStudentGrade(st1));
        assertEquals(b1.getStudentGrade(st2), course.getStudentGrade(st2));
        assertEquals(b1.getStudentGrade(st3), course.getStudentGrade(st3));

        assertEquals((int)(b1.getStudentGrade(st1) * 100 + 0.5), course.getStudentPercentGrade(st1));
        assertEquals("A", course.getStudentLetterGrade(st1));
    }

    @Test
    void testAddBinTwoWithAssignments() {
        addStudents();
        addGrades();
        course.addBin(b1);
        course.addBin(b2);
        b1.addAssignment(b1as1);
        b1.addAssignment(b1as2);
        b2.addAssignment(b2as1);
        b2.addAssignment(b2as1);
        b2.addAssignment(b2as2);

        
        double weight = b1.getWeight() + b2.getWeight();
        double avg = (b1.getWeight() * b1.getAvgGrade() + b2.getWeight() * b2.getAvgGrade()) / weight;
        assertEquals(avg, course.getAvgGrade());
        assertEquals((int)(avg * 100 + 0.5), course.getAvgPercentGrade());

        assertEquals((b1.getWeight() * b1.getStudentGrade(st1) + b2.getWeight() * b2.getStudentGrade(st1)) / weight,
                course.getStudentGrade(st1));
        assertEquals((b1.getWeight() * b1.getStudentGrade(st2) + b2.getWeight() * b2.getStudentGrade(st2)) / weight,
                course.getStudentGrade(st2));
        assertEquals((b1.getWeight() * b1.getStudentGrade(st3) + b2.getWeight() * b2.getStudentGrade(st3)) / weight,
                course.getStudentGrade(st3));
    }

    @Test
    void testGetStudentLetterGradeA() {
        addStudents();
        course.addBin(b1);
        b1.addAssignment(b1as1);
        b1as1.addGrade(st1b1ag1);
        b1as1.addGrade(st2b1ag1);
        assertEquals(b1, course.getBins().get(0));
        assertEquals(1, b1.getAssignments().size());
        assertEquals(b1as1, b1.getAssignments().get(0));
        assertTrue(course.getBins().get(0).hasStudentGrade(st1));

        assertEquals(b1as1.getStudentGrade(st1).getGrade(), course.getStudentGrade(st1));
        assertEquals("A", course.getStudentLetterGrade(st1));
        assertEquals("A", course.getStudentLetterGrade(st2));
    }

    @Test
    void testGetStudentLetterGradeB() {
        addStudents();
        course.addBin(b1);
        b1.addAssignment(b1as1);
        b1as1.addGrade(st3b1ag1);
        assertEquals("B", course.getStudentLetterGrade(st3));
    }
    
    @Test
    void testGetStudentLetterGradeCPlus() {
        addStudents();
        course.addBin(b1);
        b1.addAssignment(b1as2);
        b1as2.addGrade(st1b1ag2);
        assertEquals("C+", course.getStudentLetterGrade(st1));
    }
    
    @Test
    void testGetStudentLetterGradeC() {
        addStudents();
        course.addBin(b1);
        b1.addAssignment(b1as2);
        b1as2.addGrade(st2b1ag2);
        assertEquals("C", course.getStudentLetterGrade(st2));
    }

    @Test
    void testGetStudentLetterGradeCMinus() {
        addStudents();
        course.addBin(b2);
        b2.addAssignment(b2as1);
        b2as1.addGrade(st2b2ag1);
        assertEquals("C-", course.getStudentLetterGrade(st2));
    }
    
    @Test
    void testGetStudentLetterGradeF() {
        addStudents();
        course.addBin(b2);
        b2.addAssignment(b2as2);
        assertEquals("F", course.getStudentLetterGrade(st3));
    }
}
