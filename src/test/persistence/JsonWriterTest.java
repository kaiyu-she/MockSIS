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

public class JsonWriterTest extends JsonTest {
    private static final String EMPTY_SIS = "./data/testWriterEmptySIS.json";
    private static final String GENERAL_SIS = "./data/testWriterGeneralSIS.json";

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("\0");
            writer.open();
            fail("IOException expected");
        } catch (IOException e) {
            // passed
        }
    }

    @Test
    void testWriterEmptySIS() {
        try {
            SISystem sis = new SISystem();
            JsonWriter writer = new JsonWriter(EMPTY_SIS);
            writer.open();
            writer.write(sis);
            writer.close();

            JsonReader reader = new JsonReader(EMPTY_SIS);
            checkSISystem(sis.getStudents(), sis.getCourses(), reader.read());
        } catch (IOException e) {
            fail("IOException not expected.");
        }
    }

    @Test
    void testWriterGeneralSIS() {
        try {
            SISystem sis = new SISystem();
            sis.addStudent(new Student("John", 1));
            sis.addStudent(new Student("Ada", 2));
            sis.addCourse(new Course("math"));
            sis.getCourseByName("math").addStudent(sis.getStudentbyID(1));
            sis.getCourseByName("math").addStudent(sis.getStudentbyID(2));
            sis.getCourseByName("math").addBin(new WeightedBin("unit 1", 10.0));
            Assignment as = new Assignment("test", 20.0, 50.0);
            as.addGrade(new AssignmentGrade(sis.getStudentbyID(1), 15.0, as.getMaxAttainablePoints()));
            sis.getCourseByName("math").getBinByName("unit 1").addAssignment(as);
            sis.addCourse(new Course("english"));
            JsonWriter writer = new JsonWriter(GENERAL_SIS);
            writer.open();
            writer.write(sis);
            writer.close();

            JsonReader reader = new JsonReader(GENERAL_SIS);
            SISystem readSis = reader.read();
            checkSISystem(sis.getStudents(), sis.getCourses(), readSis);
        } catch (IOException e) {
            fail("IOException not expected.");
        }
    }
}
