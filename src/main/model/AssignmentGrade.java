package model;

/*
 * Represents a student's grade for an assignment. It is meant to be stored and
 * used by Assignment objects
 */
public class AssignmentGrade {

    /*
     * REQUIRES: student is not null, grade >= 0.0, maxGrade > 0.0
     * maxGrade should be from the owner Assignment object
     * EFFECTS: constructs an assignment grade object with given student and grade
     */
    public AssignmentGrade(Student student, double grade, double maxGrade) {
        // TODO: stub
    }

    public Student getStudent() {
        return null; // TODO: stub
    }

    public double getGrade() {
        return 0.0; // TODO: stub
    }

    public void setGrade(double grade) {
        // TODO: stub
    }

    public void setMaxGrade(double grade) {
        // TODO: stub
    }

    /*
     * EFFECTS: returns the grade relative to the maximum grade attainable
     * calculated as: grade / maxGrade
     */
    public double getRelativeGrade() {
        return 0.0; // TODO: stub
    }

    /*
     * EFFECTS: returns the grade as a percentage, rounded
     * to the nearest percent
     */
    public int getPercentGrade() {
        return 0; // TODO: stub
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
        return ""; // TODO: stub
    }
}
