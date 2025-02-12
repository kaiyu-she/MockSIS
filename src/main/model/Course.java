package model;

import java.util.List;

public class Course {

    /*
     * Effects: contructs a course with given name and grade level
     */
    public Course(String name, int gradeLevel) {
        // TODO: stub
    }

    public String getName() {
        return ""; // TODO: stub
    }

    public int getGradeLevel() {
        return 0; // TODO: stub
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a student to this course if they aren't in it already
     */
    public void addStudent(Student student) {
        // TODO: stub
    }

    /*
     * EFFECTS: returns all students enrolled in this course
     */
    public List<Student> getStudents() {
        return null; // TODO: stub
    }

    /*
     * EFFECTS: returns whether the given student is in the course or not
     */
    public boolean isStudentInCourse(Student student) {
        return false; // TODO: stub
    }

    /*
     * MODIFIES: this, bin
     * EFFECTS: adds a weighted bin to this course, and changes the ownership
     * of the bin to this course
     */
    public void addBin(WeightedBin bin) {
        // TODO: stub
    }

    /*
     * EFFECTS: returns a list of weighted bins for this course
     */
    public List<WeightedBin> getBins() {
        return null; // TODO: stub
    }

    /*
     * REQUIRES: given bin is in course
     * MODIFIES: this
     * EFFECTS: removes the grading bin from this course, along with all
     * assignments in it
     */
    public void removeBin(WeightedBin bin) {
        // TODO: stub
    }

    /*
     * EFFECTS: calculates class average for all assignments
     */
    public double getAverageGrade() {
        return 0.0; // TODO: stub
    }

    /*
     * EFFECTS: returns the class average as a percent
     */
    public int getAveragePercentGrade() {
        return 0; // TODO: stub
    }


    /*
     * REQUIRES: student is enrolled in this course
     * EFFECTS: returns the given student's grade for this course
     */
    public double getStudentGrade(Student student) {
        return 0.0; // TODO: stub
    }

    /*
     * REQUIRES: student is enrolled in this course
     * EFFECTS: returns the given student's percent grade for this course
     */
    public int getStudentPercentGrade(Student student) {
        return 0; // TODO: stub
    }

    /*
     * REQUIRES: student is enrolled in this course
     * EFFECTS: returns the given student's letter grade for this course
     */
    public String getStudentLetterGrade(Student student) {
        return ""; // TODO: stub
    }
}
