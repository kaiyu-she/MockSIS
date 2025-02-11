package model;

import java.util.List;

/*
 * Represents a bin which one or more assignments belong to, and itself belongs
 * to a course. A course has one or more bins
 * Each bin has a specified weight for calculating grades. Assignments have their
 * own weights which affects how much they contribute to the grade of the bin.
 */
public class WeightedBin {

    /*
     * REQUIRES: name is neither null nor zero-length
     * EFFECTS: constructs a weighted bin with given name and weight
     * In the case of weight = 0.0, any assignment belonging to this bin will not
     * contribute to the overall grade
     */
    public WeightedBin(String name, double weight) {
        
    }

    public String getName() {
        return ""; // TODO: stub
    }

    public double getWeight() {
        return 0.0; // TODO: stub
    }

    /*
     * REQUIRES: assignment does not yet belong to any other bin
     * MODIFIES: this
     * EFFECTS: adds an assignment to this bin
     */
    public void addAssignment(Assignment assignment) {
        // TODO: stub
    }

    /*
     * EFFECTS: returns the list of assignments of this bin
     */
    public List<Assignment> getAssignments() {
        return null; // TODO: stub
    }

    /*
     * EFFECTS: returns a list of assignments which the given student has grades for
     * If the given student has no assignments, then an empty list is returned
     */
    public List<Assignment> getStudentAssignments(Student student) {
        return null; // TODO: stub
    }

    /*
     * EFFECTS: returns the weighted average grade of all assignments in this bin
     */
    public double getAverageGrade() {
        return 0.0; // TODO: stub
    }

    /*
     * EFFECTS: returns the bin grade for given student
     * Only considers assignments which the student has a grade for when
     * calculating the grade
     */
    public double getStudentGrade(Student Student) {
        return 0.0; // TODO: stub
    }
}
