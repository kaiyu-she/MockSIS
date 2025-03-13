package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Assignment;
import model.AssignmentGrade;
import model.Course;
import model.SISystem;
import model.Student;
import model.WeightedBin;

public class JsonReader {
    private String path;

    /*
     * EFFECTS: constructs a reader to read from given path
     */
    public JsonReader(String path) {
        this.path = path;
    }

    /*
     * EFFECTS: returns a SISystem object contructed from the JSON file
     * throws IOException if an error occured when reading from the file
     */
    public SISystem read() throws IOException {
        JSONObject json = new JSONObject(readFile(path));
        return parseSISystem(json);
    }

    /*
     * EFFECTS: returns contents of file at given path as a string
     */
    private String readFile(String path) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();
        try {
            try (Stream<String> stream = Files.lines(Paths.get(path), StandardCharsets.UTF_8)) {
                stream.forEach(s -> contentBuilder.append(s));
            }
        } catch (IOException e) {
            throw new IOException("Unable to read save file");
        }
        return contentBuilder.toString();
    }

    /*
     * EFFECTS: returns a SISystem object parsed from given JSONObject
     */
    private SISystem parseSISystem(JSONObject jsonObject) {
        SISystem sis = new SISystem();
        addStudents(sis, jsonObject.getJSONArray("students"));
        addCourses(sis, jsonObject.getJSONArray("courses"));
        return sis;
    }

    /*
     * MODIFIES: sis
     * EFFECTS: adds parsed students from JSON object to given sis
     */
    private void addStudents(SISystem sis, JSONArray jsonArray) {
        for (int i = 0; i < jsonArray.length(); i++) {
            sis.addStudent(makeStudent(jsonArray.getJSONObject(i)));
        }
    }

    /*
     * EFFECTS: parses single student from JSON object
     */
    private Student makeStudent(JSONObject jsonObject) {
        return new Student(jsonObject.getString("name"), jsonObject.getInt("id"));
    }

    /*
     * MODIFIES: sis
     * EFFECTS: adds parsed courses from JSON object to given sis
     */
    private void addCourses(SISystem sis, JSONArray jsonArray) {
        for (int i = 0; i < jsonArray.length(); i++) {
            sis.addCourse(makeCourse(sis, jsonArray.getJSONObject(i)));
        }
    }

    /*
     * EFFECTS: parses single course from JSON object
     */
    private Course makeCourse(SISystem sis, JSONObject jsonObject) {
        Course course = new Course(jsonObject.getString("name"));
        for (Object id : jsonObject.getJSONArray("studentIDs")) {
            course.addStudent(sis.getStudentbyID((Integer)id));
        }
        for (Object bin : jsonObject.getJSONArray("bins")) {
            course.addBin(makeBin(sis, (JSONObject)bin));
        }
        return course;
    }

    /*
     * EFFECTS: parses single bin from JSON object
     */
    private WeightedBin makeBin(SISystem sis, JSONObject jsonObject) {
        WeightedBin bin = new WeightedBin(jsonObject.getString("name"), jsonObject.getDouble("weight"));
        for (Object assignment : jsonObject.getJSONArray("assignments")) {
            bin.addAssignment(makeAssignment(sis, (JSONObject)assignment));
        }
        return bin;
    }

    /*
     * EFFECTS: parses single assignment from JSON object
     */
    private Assignment makeAssignment(SISystem sis, JSONObject jsonObject) {
        double maxPoints = jsonObject.getDouble("maxPoints");
        Assignment assignment = new Assignment(
                jsonObject.getString("name"),
                maxPoints,
                jsonObject.getDouble("weight"));
        for (Object grade : jsonObject.getJSONArray("grades")) {
            assignment.addGrade(makeGrade(sis, (JSONObject)grade, maxPoints));
        }
        return assignment;
    }

    /*
     * EFFECTS: parses single assignment grade from JSON object
     */
    private AssignmentGrade makeGrade(SISystem sis, JSONObject jsonObject, double maxPoints) {
        return new AssignmentGrade(
                sis.getStudentbyID(jsonObject.getInt("studentID")),
                jsonObject.getDouble("points"),
                maxPoints);
    }
}
