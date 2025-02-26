package model;

import org.json.JSONObject;

import persistence.Writable;

/*
 * Represents a student's grade for an assignment. It is meant to be stored and
 * used by Assignment objects
 */
public class AssignmentGrade implements Writable {
    private Student student;
    private double maxPoints;
    private double points;

    /*
     * REQUIRES: student is not null, grade >= 0.0, maxGrade > 0.0
     * maxGrade should be from the owner Assignment object
     * EFFECTS: constructs an assignment grade object with given student and grade
     */
    public AssignmentGrade(Student student, double points, double maxPoints) {
        this.student = student;
        this.points = points;
        this.maxPoints = maxPoints;
    }

    public Student getStudent() {
        return student;
    }

    public double getPoints() {
        return points;
    }

    public void setPoints(double points) {
        this.points = points;
    }

    public double getMaxPoints() {
        return maxPoints;
    }

    public void setMaxPoints(double points) {
        this.maxPoints = points;
    }

    /*
     * EFFECTS: returns the grade relative to the maximum grade attainable
     * calculated as: grade / maxGrade
     */
    public double getGrade() {
        return points / maxPoints;
    }

    /*
     * EFFECTS: returns the grade as a percentage, rounded
     * to the nearest percent
     */
    public int getPercentGrade() {
        return (int)(getGrade() * 100 + 0.5);
    }

    /*
     * EFFECTS: returns the corresponding letter grade
     * The letter grades order follows BC's specification:
     *  A   86 - 100
     *  B   73 - 85
     *  C+  67 - 72
     *  C   60 - 66
     *  C-  50 - 59
     *  F   0  - 49
     */
    public String getLetterGrade() {
        int percentGrade = getPercentGrade();
        if (percentGrade >= 86) {
            return "A";
        } else if (percentGrade >= 73) {
            return "B";
        } else if (percentGrade >= 67) {
            return "C+";
        } else if (percentGrade >= 60) {
            return "C";
        } else if (percentGrade >= 50) {
            return "C-";
        } else {
            return "F";
        }
    }

    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("studentID", student.getId());
        jsonObject.put("points", points);
        return jsonObject;
    }
}
