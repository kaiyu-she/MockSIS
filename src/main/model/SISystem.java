package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

/*
 * Represents the system of this program
 * Stores the list of students, courses, and assignment grades
 */
public class SISystem implements Writable {
    private List<Course> courses;
    private List<Student> students;
    
    /*
     * EFFECTS: Constructs the SIS with no courses and students
     */
    public SISystem() {
        courses = new ArrayList<>();
        students = new ArrayList<>();
    }
    
    /*
     * REQUIRES: student is not null, has unique ID
     * MODIFIES: this
     * EFFECTS: adds a student to the SIS
     */
    public void addStudent(Student student) {
        students.add(student);
        EventLog.getInstance().logEvent(
                new Event(String.format("Added student %s (%d) to system", student.getName(), student.getId())));
    }
    
    /*
     * EFFECTS: returns a list of all students in the SIS
     */
    public List<Student> getStudents() {
        return students;
    }
    
    /*
     * EFFECTS: returns whether a student in the system has the given ID
     */
    public boolean hasStudentID(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return true;
            }
        }
        return false;
    }
    
    /*
     * REQUIRES: given ID exists for some student in the system
     * EFFECTS: returns the student object associated with the given ID
     */
    public Student getStudentbyID(int id) {
        Student foundStudent = null;
        for (Student student : students) {
            if (student.getId() == id) {
                foundStudent = student;
                break;
            }
        }
        return foundStudent;
    }
    
    /*
     * REQUIRES: course is not null, hasn't been added to the SIS yet
     * MODIFIES: this
     * EFFECTS: adds a course to this system
     */
    public void addCourse(Course course) {
        courses.add(course);
        EventLog.getInstance().logEvent(new Event(String.format("Added course %s to system", course.getName())));
    }
    
    /*
     * EFFECTS: returns a list of all courses in the system
     * If there are no courses, an empty list is returned
     */
    public List<Course> getCourses() {
        return courses;
    }
    
    /*
     * EFFECTS: returns whether there exists a course in the system matching given name
     */
    public boolean hasCourseByName(String name) {
        for (Course course : courses) {
            if (course.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    /*
     * REQUIRES: given name exists for some course in the system
     * EFFECTS: returns the course with the name
     */
    public Course getCourseByName(String name) {
        Course foundCourse = null;
        for (Course course : courses) {
            if (course.getName().equals(name)) {
                foundCourse = course;
                break;
            }
        }
        return foundCourse;
    }
    
    /*
     * EFFECTS: returns a list of courses which the given student is enrolled in
     * If the student is not enroled in any courses, an empty list is returned
     */
    public List<Course> getStudentCourses(Student student) {
        List<Course> studentCourses = new ArrayList<>();
        for (Course course : courses) {
            if (course.isStudentInCourse(student)) {
                studentCourses.add(course);
            }
        }
        return studentCourses;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("students", studentsToJson());
        json.put("courses", coursesToJson());
        return json;
    }
    
    /*
     * EFFECTS: returns students in this SISystem as a JSON array
     */
    private JSONArray studentsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Student student : students) {
            jsonArray.put(student.toJson());
        }
        return jsonArray;
    }

    /*
     * EFFECTS: returns courses in this SISystem as a JSON array
     */
    private JSONArray coursesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Course course : courses) {
            jsonArray.put(course.toJson());
        }
        return jsonArray;
    }
}
