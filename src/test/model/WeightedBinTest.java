package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class WeightedBinTest {
    private WeightedBin wb;
    private Assignment as1;
    private Assignment as2;
    private Student st1;
    private Student st2;
    private Student st3;
    private AssignmentGrade st1ag1;
    private AssignmentGrade st1ag2;
    private AssignmentGrade st2ag1;
    private AssignmentGrade st2ag2;
    private AssignmentGrade st3ag1;
    private AssignmentGrade st3ag2;

    @BeforeEach
    void runBefore() {
        wb = new WeightedBin("unit 1", 10.0);
        
        as1 = new Assignment("a1", 10.0, 20.0);
        as2 = new Assignment("a2", 8.0, 15.0);
        
        st1 = new Student("A", 1);
        st2 = new Student("B", 2);
        st3 = new Student("C", 3);

        st1ag1 = new AssignmentGrade(st1, as1.getMaxAttainablePoints() - 1.0, as1.getMaxAttainablePoints());
        st1ag2 = new AssignmentGrade(st1, as2.getMaxAttainablePoints() * (2 / 3), as2.getMaxAttainablePoints());
        st2ag1 = new AssignmentGrade(st2, as1.getMaxAttainablePoints() - 3.0, as1.getMaxAttainablePoints());
        st2ag2 = new AssignmentGrade(st2, as2.getMaxAttainablePoints() - 2.0, as2.getMaxAttainablePoints());
        st3ag1 = new AssignmentGrade(st3, as1.getMaxAttainablePoints() / 2.0, as1.getMaxAttainablePoints());
        st3ag2 = new AssignmentGrade(st3, as2.getMaxAttainablePoints(), as2.getMaxAttainablePoints());
    }

    @Test
    void testConstructor() {
        assertEquals("unit 1", wb.getName());
        assertEquals("unit 1", wb.toString());
        assertEquals(10.0, wb.getWeight());
        assertEquals(0, wb.getAssignments().size());
        assertTrue(wb.getStudentAssignments(st1).isEmpty());
        assertTrue(wb.getStudentAssignments(st2).isEmpty());
        assertTrue(wb.getStudentAssignments(st3).isEmpty());
        
        assertFalse(wb.hasStudentGrade(st1));
        assertEquals(0.0, wb.getAvgGrade());

        assertFalse(wb.hasAssignmentByName("a1"));
        assertNull(wb.getAssignmentByName("a1"));
    }

    @Test
    void testAddAssignment() {
        wb.addAssignment(as1);
        assertEquals(1, wb.getAssignments().size());
        assertEquals(as1, wb.getAssignments().get(0));
        assertTrue(wb.getStudentAssignments(st1).isEmpty());
        assertTrue(wb.hasAssignmentByName(as1.getName()));
        assertEquals(as1, wb.getAssignmentByName(as1.getName()));
    }
    
    @Test
    void testAddAssignmentTwo() {
        wb.addAssignment(as1);
        assertEquals(1, wb.getAssignments().size());
        assertEquals(as1, wb.getAssignments().get(0));
        assertTrue(wb.hasAssignmentByName(as1.getName()));
        assertEquals(as1, wb.getAssignmentByName(as1.getName()));

        wb.addAssignment(as2);
        assertEquals(2, wb.getAssignments().size());
        assertEquals(as2, wb.getAssignments().get(1));
        assertTrue(wb.hasAssignmentByName(as2.getName()));
        assertEquals(as2, wb.getAssignmentByName(as2.getName()));

        assertFalse(wb.hasStudentGrade(st2));
    }

    @Test
    void testAddAssignmentOneAssignmentOneGrade() {
        wb.addAssignment(as1);
        as1.addGrade(st1ag1);

        assertEquals(1, wb.getAssignments().size());
        assertEquals(1, wb.getStudentAssignments(st1).size());
        assertTrue(wb.hasStudentGrade(st1));
        assertEquals(as1, wb.getStudentAssignments(st1).get(0));
        assertEquals(st1ag1.getGrade(), wb.getStudentGrade(st1));
        assertEquals(st1ag1.getGrade(), wb.getAvgGrade());
    }

    @Test
    void testAddAssignmentOneAssignmentThreeGrades() {
        wb.addAssignment(as2);
        as2.addGrade(st1ag2);
        as2.addGrade(st2ag2);
        as2.addGrade(st3ag2);
            
        assertEquals(1, wb.getAssignments().size());
        
        assertEquals(1, wb.getStudentAssignments(st1).size());
        assertEquals(1, wb.getStudentAssignments(st2).size());
        assertEquals(1, wb.getStudentAssignments(st3).size());
        assertEquals(as2, wb.getStudentAssignments(st1).get(0));
        assertEquals(as2, wb.getStudentAssignments(st2).get(0));
        assertEquals(as2, wb.getStudentAssignments(st3).get(0));

        assertEquals(st1ag2.getGrade(), wb.getStudentGrade(st1));
        assertEquals(st2ag2.getGrade(), wb.getStudentGrade(st2));
        assertEquals(st3ag2.getGrade(), wb.getStudentGrade(st3));
        assertEquals((st1ag2.getGrade() + st2ag2.getGrade() + st3ag2.getGrade()) / 3, wb.getAvgGrade());
    }

    @Test
    void testAddAssignmentTwoAssignmentsOneStudent() {
        wb.addAssignment(as1);
        wb.addAssignment(as2);
        as1.addGrade(st1ag1);
        as2.addGrade(st1ag2);

        assertEquals(2, wb.getAssignments().size());
        assertEquals(2, wb.getStudentAssignments(st1).size());
        assertEquals(as1, wb.getStudentAssignments(st1).get(0));
        assertEquals(as2, wb.getStudentAssignments(st1).get(1));
        
        double grade = (as1.getWeight() * st1ag1.getGrade() + as2.getWeight() * st1ag2.getGrade())
                       / (as1.getWeight() + as2.getWeight());
        assertEquals(grade, wb.getStudentGrade(st1));
        assertEquals(grade, wb.getAvgGrade());
    }

    @Test
    void testAddAssignmentTwoAssignmentsThreeStudents() {
        addTwoAssignmentsThreeStudents();

        assertEquals(2, wb.getAssignments().size());
        assertEquals(2, wb.getStudentAssignments(st1).size());
        assertEquals(2, wb.getStudentAssignments(st2).size());
        assertEquals(2, wb.getStudentAssignments(st3).size());

        List<Assignment> st1as = new ArrayList<>();
        st1as.add(as1);
        st1as.add(as2);
        assertEquals(st1as, wb.getStudentAssignments(st1));
        
        double weight = as1.getWeight() + as2.getWeight();
        double average = (as1.getWeight() * as1.getAvgGrade() + as2.getWeight() * as2.getAvgGrade()) / weight;
        double st1g = (as1.getWeight() * st1ag1.getGrade() + as2.getWeight() * st1ag2.getGrade()) / weight;
        double st2g = (as1.getWeight() * st2ag1.getGrade() + as2.getWeight() * st2ag2.getGrade()) / weight;
        double st3g = (as1.getWeight() * st3ag1.getGrade() + as2.getWeight() * st3ag2.getGrade()) / weight;

        assertEquals(st1g, wb.getStudentGrade(st1));
        assertEquals(st2g, wb.getStudentGrade(st2));
        assertEquals(st3g, wb.getStudentGrade(st3));
        assertEquals(average, wb.getAvgGrade());
    }

    private void addTwoAssignmentsThreeStudents() {
        wb.addAssignment(as1);
        wb.addAssignment(as2);
        as1.addGrade(st1ag1);
        as1.addGrade(st2ag1);
        as1.addGrade(st3ag1);
        as2.addGrade(st1ag2);
        as2.addGrade(st2ag2);
        as2.addGrade(st3ag2);
    }
}
