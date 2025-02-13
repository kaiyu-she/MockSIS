package model;

import java.util.List;

/*
 * Represents the system of this program
 * Stores the list of students, courses, and assignment grades
 */
public class SISystem {

    /*
     * EFFECTS: Constructs the SIS with no courses and students
     */
    public SISystem() {

    }

    /*
     * REQUIRES: student is not null, hasn't been added to the SIS yet
     * MODIFIES: this
     * EFFECTS: adds a student to the SIS
     */
    public void addStudent(Student student) {
        // TODO: stub
    }

    /*
     * EFFECTS: returns a list of all students in the SIS
     */
    public List<Student> getStudents() {
        return null; // TODO: stub
    }
    
    /*
    * REQUIRES: course is not null, hasn't been added to the SIS yet
    * MODIFIES: this
    * EFFECTS: adds a course to this system
    */
    public void addCourse(Course course) {
        // TODO: stub
    }
    
    /*
    * EFFECTS: returns a list of all courses in the system
    * If there are no courses, an empty list is returned
    */
    public List<Course> getCourses() {
        return null; // TODO: stub
    }
    
    /*
     * EFFECTS: returns a list of courses which the given student is enrolled in
     * If the student is not enroled in any courses, an empty list is returned
     */
    public List<Course> getStudentCourses(Student student) {
        return null; // TODO: stub
    }
}
