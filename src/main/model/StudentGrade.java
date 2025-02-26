package model;

/*
 * An abstract class containing common methods for producing student grades
 */
public abstract class StudentGrade {
    /*
     * REQUIRES: 0 <= grade <= 1
     * EFFECTS: returns the given grade as a perent, rounded
     */
    protected int getPercentFromGrade(double grade) {
        return (int)(grade * 100 + 0.5);
    }

    /*
     * EFFECTS: returns the given percent's corresponding letter grade
     * The letter grades' order follows BC's specification:
     * A   86 - 100
     * B   73 - 85
     * C+  67 - 72
     * C   60 - 66
     * C-  50 - 59
     * F   0  - 49
     */
    protected String getLetterGradeFromPercent(int percent) {
        if (percent >= 86) {
            return "A";
        } else if (percent >= 73) {
            return "B";
        } else if (percent >= 67) {
            return "C+";
        } else if (percent >= 60) {
            return "C";
        } else if (percent >= 50) {
            return "C-";
        } else {
            return "F";
        }
    }
}
