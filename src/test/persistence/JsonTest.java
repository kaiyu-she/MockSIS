package persistence;

import model.Assignment;
import model.AssignmentGrade;
import model.Course;
import model.SISystem;
import model.Student;
import model.WeightedBin;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class JsonTest {
    protected void checkSISystem(List<Student> students, List<Course> courses, SISystem sis) {
        checkStudents(students, sis.getStudents());
        checkCourses(courses, sis.getCourses());        
    }
    
    protected void checkStudents(List<Student> expected, List<Student> actual) {
        assertEquals(expected.size(), actual.size());
        for (int i = 0; i < expected.size(); i++) {
            Student student = expected.get(i);
            checkStudent(student.getName(), student.getId(), actual.get(i));
        }
    }

    protected void checkStudent(String name, int id, Student student) {
        assertEquals(name, student.getName());
        assertEquals(id, student.getId());
    }

    protected void checkCourses(List<Course> expected, List<Course> actual) {
        assertEquals(expected.size(), actual.size());
        for (int i = 0; i < expected.size(); i++) {
            Course course = expected.get(i);
            checkCourse(course.getName(), course.getStudents(), course.getBins(), actual.get(i));
        }
    }

    protected void checkCourse(String name, List<Student> students, List<WeightedBin> bins, Course course) {
        assertEquals(name, course.getName());
        checkStudents(students, course.getStudents());
        assertEquals(bins.size(), course.getBins().size());
        for (int i = 0; i < bins.size(); i++) {
            WeightedBin bin = bins.get(i);
            checkWeightedBin(bin.getName(), bin.getWeight(), bin.getAssignments(), course.getBins().get(i));
        }
    }

    protected void checkWeightedBin(String name, double weight, List<Assignment> assignments, WeightedBin bin) {
        assertEquals(name, bin.getName());
        assertEquals(weight, bin.getWeight());
        assertEquals(assignments.size(), bin.getAssignments().size());
        for (int i = 0; i < assignments.size(); i++) {
            Assignment assignment = assignments.get(i);
            checkAssignment(
                    assignment.getName(),
                    assignment.getMaxAttainablePoints(),
                    assignment.getWeight(),
                    assignment.getGrades(),
                    bin.getAssignments().get(i));
        }
    }

    protected void checkAssignment(String name, double maxPoints, double weight, List<AssignmentGrade> grades,
            Assignment assignment) {
        assertEquals(name, assignment.getName());
        assertEquals(maxPoints, assignment.getMaxAttainablePoints());
        assertEquals(weight, assignment.getWeight());
        assertEquals(grades.size(), assignment.getGrades().size());
        for (int i = 0; i < grades.size(); i++) {
            AssignmentGrade grade = grades.get(i);
            checkAssignmentGrade(
                    grade.getStudent(),
                    grade.getPoints(),
                    grade.getMaxPoints(),
                    assignment.getGrades().get(i));
        }
    }

    protected void checkAssignmentGrade(Student student, double points, double maxPoints,
            AssignmentGrade assignmentGrade) {
        checkStudent(student.getName(), student.getId(), assignmentGrade.getStudent());
        assertEquals(points, assignmentGrade.getPoints());
        assertEquals(maxPoints, assignmentGrade.getMaxPoints());
    }
}
