package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

/*
 * Represents a bin which one or more assignments belong to, and itself belongs
 * to a course. A course has one or more bins
 * Each bin has a specified weight for calculating grades. Assignments have their
 * own weights which affects how much they contribute to the grade of the bin.
 */
public class WeightedBin implements Writable {
    private String name;
    private double weight;
    private List<Assignment> assignments;

    /*
     * REQUIRES: name is neither null nor zero-length
     * EFFECTS: constructs a weighted bin with given name and weight
     * In the case of weight = 0.0, any assignment belonging to this bin will not
     * contribute to the overall grade
     */
    public WeightedBin(String name, double weight) {
        this.name = name;
        this.weight = weight;
        this.assignments = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    /*
     * REQUIRES: assignment does not yet belong to any other bin
     * MODIFIES: this
     * EFFECTS: adds an assignment to this bin
     */
    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
        EventLog.getInstance().logEvent(
                new Event(String.format("Added assignment %s (total points %.2f weight %.2f) to bin %s",
                        assignment.getName(), assignment.getMaxAttainablePoints(), assignment.getWeight(), name)));
    }

    /*
     * EFFECTS: returns the list of assignments of this bin
     */
    public List<Assignment> getAssignments() {
        return assignments;
    }

    /*
     * EFFECTS: returns a list of assignments which the given student has grades for
     * If the given student has no assignments, then an empty list is returned
     */
    public List<Assignment> getStudentAssignments(Student student) {
        List<Assignment> studentAssignments = new ArrayList<>();
        for (Assignment assignment : assignments) {
            if (assignment.hasStudentGrade(student)) {
                studentAssignments.add(assignment);
            }
        }

        return studentAssignments;
    }

    /*
     * EFFECTS: returns whether the given student has grades for any assignment in this bin
     */
    public boolean hasStudentGrade(Student student) {
        for (Assignment assignment : assignments) {
            if (assignment.hasStudentGrade(student)) {
                return true;
            }
        }
        return false;
    }

    /*
     * EFFECTS: returns whether an assignment with given name exists
     */
    public boolean hasAssignmentByName(String name) {
        for (Assignment assignment : assignments) {
            if (assignment.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /*
     * REQUIRES: given name exists for some assignment in bin
     * EFFECTS: returns the assignment associated with the name
     */
    public Assignment getAssignmentByName(String name) {
        Assignment foundAssignment = null;
        for (Assignment assignment : assignments) {
            if (assignment.getName().equals(name)) {
                foundAssignment = assignment;
                break;
            }
        }
        return foundAssignment;
    }
    
    /*
     * EFFECTS: returns the weighted average grade of all assignments in this bin
     */
    public double getAvgGrade() {
        double average = 0.0;
        if (!assignments.isEmpty()) {
            double total = 0.0;
            double totalWeight = 0.0;
            for (Assignment assignment : assignments) {
                total += assignment.getWeight() * assignment.getAvgGrade();
                totalWeight += assignment.getWeight();
            }
            average = total / totalWeight;
        }
        return average;
    }

    /*
     * REQUIRES: given student has at least one graded assignment for this bin
     * EFFECTS: returns the bin grade for given student
     * Only considers assignments which the student has a grade for when calculating the average
     */
    public double getStudentGrade(Student student) {
        double total = 0.0;
        double totalWeight = 0.0;
        for (Assignment assignment : getStudentAssignments(student)) {
            total += assignment.getWeight() * assignment.getStudentGrade(student).getGrade();
            totalWeight += assignment.getWeight();
        }
        return total / totalWeight;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("weight", weight);
        json.put("assignments", assignmentsToJson());
        return json;
    }

    /*
     * EFFECTS: returns assignments in this bin as a JSON array
     */
    private JSONArray assignmentsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Assignment assignment : assignments) {
            jsonArray.put(assignment.toJson());
        }
        return jsonArray;
    }

    @Override
    public String toString() {
        return name;
    }
}
