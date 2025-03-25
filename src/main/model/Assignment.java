package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

/*
 * Represents an assignment, with a name, maximum grade attainable, and weight.
 * Per-student grades are stored in this class
 * In this system, grades are out of 1.0 (maximum points achieved) or 100 in
 * percentage form (integer)
 */
public class Assignment implements Writable {
    private String name;
    private double maxAttainablePoints;
    private double weight;
    private List<AssignmentGrade> grades;

    /*
     * REQUIRES: maxPoints > 0.0 AND weight >= 0.0
     * maxPoints is the maximum attainable points for this assignment, used to
     * calculate grades
     * EFFECTS: constructs an assignment 
     */
    public Assignment(String name, double maxAttainablePoints, double weight) {
        this.name = name;
        this.maxAttainablePoints = maxAttainablePoints;
        this.weight = weight;
        this.grades = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getMaxAttainablePoints() {
        return maxAttainablePoints;
    }

    public double getWeight() {
        return weight;
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a student's grade to this assignment if the student
     * doesn't already have one
     */
    public void addGrade(AssignmentGrade assignmentGrade) {
        if (!hasStudentGrade(assignmentGrade.getStudent())) {
            // new student grade, add to grades
            grades.add(assignmentGrade);
            EventLog.getInstance().logEvent(
                    new Event(String.format("Added grade (student %s, points %.2f) to assignment %s",
                            assignmentGrade.getStudent().getName(), assignmentGrade.getPoints(), name)));
        }
    }

    public List<AssignmentGrade> getGrades() {
        return grades;
    }

    /*
     * EFFECTS: returns the maximum grade of this assignment
     * 0.0 is returned if there are no grades
     */
    public double getMaxGrade() {
        double maxGrade = 0.0;
        for (AssignmentGrade grade : grades) {
            if (maxGrade < grade.getGrade()) {
                maxGrade = grade.getGrade();
            }
        }
        return maxGrade;
    }

    /*
     * EFFECTS: returns the average grade for this assignment
     * 0.0 is returned if there are no grades
     */
    public double getAvgGrade() {
        double averageGrade = 0.0;
        if (!grades.isEmpty()) {
            double total = 0.0;
            for (AssignmentGrade grade : grades) {
                total += grade.getGrade();
            }
            averageGrade = total / grades.size();
        }
        return averageGrade;
    }

    /*
     * REQUIRES: student has a grade for this assignment
     * EFFECTS: returns the grade object for the given student
     */
    public AssignmentGrade getStudentGrade(Student student) {
        for (AssignmentGrade grade : grades) {
            if (grade.getStudent().equals(student)) {
                return grade;
            }
        }
        return null;
    }

    /*
     * EFFECTS: returns whether the student has a grade for this assignment or not
     */
    public boolean hasStudentGrade(Student student) {
        // search for AssignmentGrade object with student
        for (AssignmentGrade grade : grades) {
            if (grade.getStudent().equals(student)) {
                // found student, return
                return true;
            }
        }
        return false;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("maxPoints", maxAttainablePoints);
        json.put("weight", weight);
        json.put("grades", gradesToJson());
        return json;
    }

    /*
     * EFFECTS: returns grades in this Assignment as a JSON array
     */
    private JSONArray gradesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (AssignmentGrade grade : grades) {
            jsonArray.put(grade.toJson());
        }
        return jsonArray;
    }

    @Override
    public String toString() {
        return name;
    }
}
