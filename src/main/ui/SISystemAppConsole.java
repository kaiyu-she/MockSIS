package ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Assignment;
import model.AssignmentGrade;
import model.Course;
import model.SISystem;
import model.Student;
import model.WeightedBin;

public class SISystemAppConsole {

    /*
     * EFFECTS: runs the SISystem console application
     */
    public SISystemAppConsole() {
        // TODO: stub
    }

    /*
     * MODIFIES: this
     * EFFECTS: initializes SISystem and scanner objects
     */
    private void init() {
        // TODO: stub
    }

    /*
     * MODIFIES: this
     * EFFECTS: processes main level
     */
    private void runSIS() {
        // TODO: stub
    }

    /*
     * REQUIRES: students list is not empty
     * EFFECTS: prints out all students in given list
     */
    public void printListStudents(List<Student> students) {
        // TODO: stub
    }

    /*
     * REQUIRES: students list is not empty
     * EFFECTS: returns a chosen student (by user) from list by ID
     */
    public Student chooseStudent(List<Student> students) {
        return null; // TODO: stub
    }

    /*
     * REQUIRES: prompt is neither empty nor blank
     * EFFECTS: returns a user given string, neither empty nor null
     */
    private String promptString(String prompt) {
        return ""; // TODO: stub
    }

    /*
     * EFFECTS: displays options for main level menu
     */
    private void displayMainMenu() {
        // TODO: stub
    }

    /*
     * MODIFIES : this
     * EFFECTS: processes main level commands
     */
    private void processMainMenu(String command) {
        // TODO: stub
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a unique student to the system by user input
     */
    private void doSISystemAddStudent() {
        // TODO: stub
    }

    /*
     * EFFECTS: prints out list of students in system
     */
    private void doSISystemViewStudents() {
        // TODO: stub
    }

    /*
     * EFFECTS: prints information of student by user input
     * prints name, id, and courses with grades if any
     */
    private void doSISystemViewStudent() {
        // TODO: stub
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a unique course to the system by user input
     */
    private void doSISystemAddCourse() {
        // TODO: stub
    }

    /*
     * EFFECTS: prints list of courses in system
     */
    private void doSISystemViewCourses() {
        // TODO: stub
    }

    /*
     * MODIFIES: this
     * EFFECTS: selects a course to work on by user input
     * enters the course level menu after selection
     */
    private void doCourseSelection() {
        // TODO: stub
    }

    /*
     * REQUIRES: course exists in system
     * MODIFIES: this
     * EFFECTS: processes course level commands
     */
    private void doCourseMenu(Course course) {
        // TODO: stub
    }

    /*
     * EFFECTS: displays options for course level menu
     */
    private void displayCourseMenu() {
        // TODO: stub
    }

    /*
     * REQUIRES: course exists in system
     * EFFECTS: returns list of students not in course
     */
    private List<Student> getNotYetAdded(Course course) {
        return null; // TODO: stub
    }

    /*
     * REQUIRES: course exists in system
     * MODIFIES: course
     * EFFECTS: adds a student to the course by user input
     */
    private void doCourseAddStudent(Course course) {
        // TODO: stub
    }

    /*
     * REQUIRES: course exists in system
     * EFFECTS: prints out list of students in course with their averages
     */
    private void doCourseViewStudents(Course course) {
        // TODO: stub
    }

    /*
     * REQUIRES: course exists in system
     * MODIFIES: course
     * EFFECTS: adds a new bin to the course by user input
     */
    private void doCourseAddBin(Course course) {
        // TODO: stub
    }

    /*
     * REQUIRES: course exists in system
     * EFFECTS: prints out list of bins in course
     */
    private void doCourseViewBins(Course course) {
        // TODO: stub
    }

    /*
     * REQUIRES: course exists in system
     * MODIFIES: course
     * EFFECTS: selects a bin to work on by user input
     * enters the bin level menu after selection
     */
    private void doBinSelection(Course course) {
        // TODO: stub
    }

    /*
     * REQUIRES: course exists in system, bin exists in course
     * MODIFIES: bin
     * EFFECTS: processes bin level menu
     */
    private void doBinMenu(Course course, WeightedBin bin) {
        // TODO: stub
    }

    /*
     * EFFECTS: displays options of bin level menu
     */
    private void displayBinMenu() {
        // TODO: stub
    }

    /*
     * REQUIRES: bin exists in course
     * EFFECTS: prints out list of assignments in bin
     */
    private void doBinViewAssignments(WeightedBin bin) {
        // TODO: stub
    }

    /*
     * REQUIRES: prompt is neither blank nor empty
     * EFFECTS: returns a user given non-negative double
     */
    private double promptDoubleNonNegative(String prompt) {
        return 0.0; // TODO: stub
    }

    /*
     * REQUIRES: prompt is neither blank nor empty
     * EFFECTS: returns a user given positive double
     */
    private double promptDoublePositive(String prompt) {
        return 0.0; // TODO: stub
    }

    /*
     * REQUIRES: bin exists in course
     * MODIFIES: bin
     * EFFECTS: adds an assignment to bin by user input
     */
    private void doBinAddAssignment(WeightedBin bin) {
        // TODO: stub
    }

    /*
     * REQUIRES: course exists in system, assignment exists in bin
     * EFFECTS: returns a list of students without assignment grade
     */
    private List<Student> getNotYetGraded(Course course, Assignment assignment) {
        return null; // TODO: stub
    }

    /*
     * REQUIRES: bin exists in course
     * EFFECTS: returns assignment in bin by user input
     */
    private Assignment chooseAssignment(WeightedBin bin) {
        return null; // TODO: stub
    }

    /*
     * REQUIRES: course exists in system, bin exists in course
     * MODIFIES: bin
     * EFFECTS: adds a grade to an assignment in bin by user input
     */
    private void doBinAddAssignmentGrade(Course course, WeightedBin bin) {
        // TODO: stub
    }
}
