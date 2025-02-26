package persistence;

import model.Assignment;
import model.AssignmentGrade;
import model.Course;
import model.SISystem;
import model.Student;
import model.WeightedBin;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/nofile");
        try {
            SISystem sis = reader.read();
            fail("IOException expected (no exist file).");
        } catch (IOException e) {
            // passed
        }
    }

    @Test
    void testReaderEmptySis() {
        JsonReader reader = new JsonReader("./data/testReaderEmptySIS.json");
        try {
            SISystem sis = reader.read();
            assertTrue(sis.getStudents().isEmpty());
            assertTrue(sis.getCourses().isEmpty());
        } catch (IOException e) {
            fail("IOException not expected (couldn't read file).");
        }
    }

    @Test
    void testReaderGeneralSis() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralSIS.json");
        try {
            SISystem sis = new SISystem();
            sis.addStudent(new Student("Francis", 1));
            sis.addStudent(new Student("John", 2));
            Course course = new Course("math");
            course.addStudent(sis.getStudentbyID(1));
            WeightedBin bin = new WeightedBin("exam", 20.0);
            bin.addAssignment(new Assignment("midterm", 100.0, 30.0));
            bin.getAssignmentByName("midterm").addGrade(new AssignmentGrade(sis.getStudentbyID(1), 80.0, 100.0));
            course.addBin(bin);
            sis.addCourse(course);

            SISystem readSis = reader.read();
            checkSISystem(sis.getStudents(), sis.getCourses(), readSis);
        } catch (IOException e) {
            fail("IOException not expected (could't read file).");
        }
    }
}
