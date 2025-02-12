package model;

import java.util.List;

/*
 * Represents an assignment, with a name, maximum grade attainable, and weight.
 * Per-student grades are stored in this class
 * In this system, grades are out of 1.0 (maximum points achieved) or 100 in
 * percentage form (integer)
 */
public class Assignment {

    /*
     * REQUIRES: maxPoints > 0.0 AND weight >= 0.0
     * maxPoints is the maximum attainable points for this assignment, used to
     * calculate grades
     * EFFECTS: constructs an assignment 
     */
    public Assignment(String name, double maxAttainablePoints, double weight) {
        // TODO: stub
    }

    public String getName() {
        return ""; // TODO: stub
    }

    public double getMaxAttainablePoints() {
        return 0.0; // TODO: stub
    }

    public double getWeight() {
        return 0.0; // TODO: stub
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a student's grade to this assignment if the student
     * doesn't already have one
     */
    public void addGrade(AssignmentGrade grade) {
        // TODO: stub
    }

    public List<AssignmentGrade> getGrades() {
        return null;
    }

    /*
     * EFFECTS: returns the maximum grade of this assignment
     * 0.0 is returned if there are no grades
     */
    public double getMaxGrade() {
        return 0.0; // TODO: stub
    }

    /*
     * EFFECTS: returns the average grade for this assignment
     * 0.0 is returned if there are no grades
     */
    public double getAvgGrade() {
        return 0.0; // TODO: stub
    }

    /*
     * REQUIRES: student has a grade for this assignment
     * EFFECTS: returns the grade object for the given student
     */
    public AssignmentGrade getStudentGrade(Student student) {
        return null; // TODO: stub
    }

    /*
     * EFFECTS: returns whether the student has a grade for this assignment or not
     */
    public boolean hasStudentGrade(Student student) {
        return false;
    }
}
