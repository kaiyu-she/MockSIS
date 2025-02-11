package model;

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
     * EFFECTS: adds a student's grade to this assignment
     */
    public void addGrade(AssignmentGrade grade) {
        // TODO: stub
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
     * EFFECTS: returns the grade attained by the given student
     */
    public double getStudentGrade(Student student) {
        return 0.0; // TODO: stub
    }

    /*
     * REQUIRES: student has a grade for this assignment
     * EFFECTS: return the points attained by the given student
     */
    public double getStudentPoints(Student student) {
        return 0.0; // TODO: stub
    }
}
