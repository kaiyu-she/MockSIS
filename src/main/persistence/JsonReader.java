package persistence;

import java.io.IOException;

import org.json.JSONObject;

import model.SISystem;

public class JsonReader {

    /*
     * EFFECTS: constructs a reader to read from given path
     */
    public JsonReader(String path) {
        // TODO: stub
    }

    /*
     * EFFECTS: returns a SISystem object contructed from the JSON file
     * throws IOException if an error occured when reading from the file
     */
    public SISystem read() throws IOException {
        return null; // TODO: stub
    }

    /*
     * EFFECTS: returns contents of file at given path as a string
     */
    private String readFile(String path) throws IOException {
        return ""; // TODO: stub
    }

    /*
     * EFFECTS: returns a SISystem object parsed from given JSONObject
     */
    private SISystem parseSISystem(JSONObject jsonObject) {
        return null; // TODO: stub
    }

    /*
     * MODIFIES: sis
     * EFFECTS: adds parsed students from JSON object to given sis
     */
    private void addStudents(SISystem sis, JSONObject jsonObject) {
        // TODO: stub
    }

    /*
     * MODIFIES: sis
     * EFFECTS: parses single student from JSON object and adds to given sis
     */
    private void addStudent(SISystem sis, JSONObject jsonObject) {
        // TODO: stub   
    }

    /*
     * MODIFIES: sis
     * EFFECTS: adds parsed courses from JSON object to given sis
     */
    private void addCourses(SISystem sis, JSONObject jsonObject) {
        // TODO: stub
    }

    /*
     * MODIFIES: sis
     * EFFECTS: parses single course from JSON object and adds to given sis
     */
    private void addCourse(SISystem sis, JSONObject jsonObject) {
        // TODO: stub   
    }

    /*
     * MODIFIES: sis
     * EFFECTS: adds parsed bins from JSON object to given sis
     */
    private void addBins(SISystem sis, JSONObject jsonObject) {
        // TODO: stub
    }

    /*
     * MODIFIES: sis
     * EFFECTS: parses single bin from JSON object and adds to given sis
     */
    private void addBin(SISystem sis, JSONObject jsonObject) {
        // TODO: stub   
    }

    /*
     * MODIFIES: sis
     * EFFECTS: adds parsed assginments from JSON object to given sis
     */
    private void addAssignments(SISystem sis, JSONObject jsonObject) {
        // TODO: stub
    }

    /*
     * MODIFIES: sis
     * EFFECTS: parses single assignment from JSON object and adds to given sis
     */
    private void addAssignment(SISystem sis, JSONObject jsonObject) {
        // TODO: stub   
    }

    /*
     * MODIFIES: sis
     * EFFECTS: adds parsed assignment grades from JSON object to given sis
     */
    private void addAssignmentGrades(SISystem sis, JSONObject jsonObject) {
        // TODO: stub
    }

    /*
     * MODIFIES: sis
     * EFFECTS: parses single assignment grade from JSON object and adds to given sis
     */
    private void addAssignmentGrade(SISystem sis, JSONObject jsonObject) {
        // TODO: stub   
    }
}
