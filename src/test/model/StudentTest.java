package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {
    private Student student;

    @BeforeEach
    void runBefore() {
        student = new Student("Joe", 132);
    }

    @Test
    void testConstructor() {
        assertEquals("Joe", student.getName());
        assertEquals(132, student.getId());
        assertEquals("Joe", student.toString());
    }
}
