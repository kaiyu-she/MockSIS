package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Assignment;
import model.AssignmentGrade;
import model.Course;
import model.SISystem;
import model.Student;
import model.WeightedBin;
import persistence.JsonReader;
import persistence.JsonWriter;

public class SISystemAppConsole {
    private static final String JSON_STORE = "./data/sis.json";
    private SISystem sis;
    private Scanner input;
    private String commandPrompt = ">";
    private JsonReader reader;
    private JsonWriter writer;

    /*
     * EFFECTS: runs the SISystem console application
     */
    public SISystemAppConsole() {
        runSIS();
    }

    /*
     * MODIFIES: this
     * EFFECTS: initializes SISystem and scanner objects
     */
    private void init() {
        input = new Scanner(System.in);
        reader = new JsonReader(JSON_STORE);
        writer = new JsonWriter(JSON_STORE);
        userLoadSIS();
        input.useDelimiter("\r?\n|\r");
    }

    /*
     * MODIFIES: this
     * EFFECTS: load SIS from disk if exists and user chooses so, otherwise create new SIS
     */
    private void userLoadSIS() {
        // preemptively instantiate new SIS. If persistence file does not load, a new object need not be created again
        sis = new SISystem();
        if (Files.exists(Paths.get(JSON_STORE)) && promptBoolean("Would you like to load the system from file? ")) {
            loadSIS();
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: saves SIS to disk if user chooses so
     */
    private void userSaveSIS() {
        if (promptBoolean("Would you like to save the system to file? ")) {
            saveSIS();
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: loads SIS from disk
     */
    private void loadSIS() {
        try {
            sis = reader.read();
            System.out.println("Loaded system from disk");
        } catch (IOException e) {
            System.out.println("Unable to read file");
        }
    }

    /*
     * EFFECTS: saves SIS to disk
     */
    private void saveSIS() {
        try {
            writer.writeSIS(sis);
            System.out.println("Saved system to disk");
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write file");
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: processes main level
     */
    private void runSIS() {
        String command = null;

        init();

        while (true) {
            displayMainMenu();
            command = input.next();
            if (command.equals("q")) {
                userSaveSIS();
                System.out.println("Exiting");
                break;
            }
            processMainMenu(command);
        }
    }

    /*
     * REQUIRES: students list is not empty
     * EFFECTS: prints out all students in given list
     */
    public void printListStudents(List<Student> students) {
        for (Student student : students) {
            System.out.printf("%d\t%s\n", student.getId(), student.getName());
        }
    }

    /*
     * REQUIRES: students list is not empty
     * EFFECTS: returns a chosen student (by user) from list by ID
     */
    public Student chooseStudent(List<Student> students) {
        printListStudents(students);
        int id = 0;
        Student chosenStudent = null;
        while (chosenStudent == null) {
            System.out.print("Select ID: ");
            try {
                id = Integer.parseInt(input.next(), 10);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
                continue;
            }
            for (Student student : students) {
                if (student.getId() == id) {
                    chosenStudent = student;
                    break;
                }
            }
        }

        return chosenStudent;
    }

    /*
     * REQUIRES: prompt is neither empty nor blank
     * EFFECTS: returns a user given string, neither empty nor null
     */
    private String promptString(String prompt) {
        String result = "";
        do {
            System.out.print(prompt);
            result = input.next();
        } while (result.isEmpty() || result.isBlank());
        return result;
    }

    /*
     * REQUIRES: prompt is neither empty nor blank
     * EFFECTS: returns a user given boolean
     * Expects "y"(true)/"n"(false) from user input
     */
    private boolean promptBoolean(String prompt) {
        String userInput = "";
        do {
            System.out.printf("%s(y/n): ", prompt);
            userInput = input.next();
        } while (!userInput.equals("y") && !userInput.equals("n"));
        if (userInput.equals("y")) {
            return true;
        } else {
            return false;
        }
    }

    /*
     * EFFECTS: displays options for main level menu
     */
    private void displayMainMenu() {
        System.out.println("Select from");
        System.out.println("\tsa -> add a student");
        System.out.println("\tsv -> view all students");
        System.out.println("\tsq -> view information on a specific student");
        System.out.println("\tca -> add a course");
        System.out.println("\tcv -> view all courses");
        System.out.println("\tce -> edit a course");
        System.out.println("\tpl -> load system from disk");
        System.out.println("\tps -> save system to disk");
        System.out.println("\tq -> exit the program");
        System.out.print(commandPrompt);
    }

    /*
     * MODIFIES : this
     * EFFECTS: processes main level commands
     */
    private void processMainMenu(String command) {
        if (command.equals("sa")) {
            doSISystemAddStudent();
        } else if (command.equals("sv")) {
            doSISystemViewStudents();
        } else if (command.equals("sq")) {
            doSISystemViewStudent();
        } else if (command.equals("ca")) {
            doSISystemAddCourse();
        } else if (command.equals("cv")) {
            doSISystemViewCourses();
        } else if (command.equals("ce")) {
            doCourseSelection();
        } else if (command.equals("pl")) {
            loadSIS();
        } else if (command.equals("ps")) {
            saveSIS();
        } else {
            System.out.println("Invalid selection");
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a unique student to the system by user input
     */
    private void doSISystemAddStudent() {
        String name = "";
        int id = 0;
        do {
            System.out.print("Enter the student's name: ");
            name = input.next();
        } while (name.isBlank() || name.isEmpty());
        do {
            System.out.print("Enter the student's id: ");
            try {
                id = Integer.parseInt(input.next(), 10);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
                continue;
            }
        } while (id <= 0);
        if (sis.hasStudentID(id)) {
            System.out.println("ERROR: another student already has that ID");
            return;
        }
        sis.addStudent(new Student(name, id));
        System.out.printf("Added student %s (ID: %d)\n", name, id);
    }

    /*
     * EFFECTS: prints out list of students in system
     */
    private void doSISystemViewStudents() {
        if (sis.getStudents().isEmpty()) {
            System.out.println("No students in system");
            return;
        }
        printListStudents(sis.getStudents());
    }

    /*
     * EFFECTS: prints information of student by user input
     * prints name, id, and courses with grades if any
     */
    private void doSISystemViewStudent() {
        // get student id
        // print name, id, grades
        int id = 0;
        do {
            System.out.print("Enter ID of student to view: ");
            try {
                id = Integer.parseInt(input.next(), 10);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, must be a positive integer");
                continue;
            }
        } while (!sis.hasStudentID(id));
        Student student = sis.getStudentbyID(id);

        System.out.printf("%s (ID: %d)\n", student.getName(), student.getId());

        List<Course> studentCourses = sis.getStudentCourses(student);
        if (!studentCourses.isEmpty()) {
            for (Course course : studentCourses) {
                System.out.printf("%s\t\t%d (%s)",
                        course.getName(),
                        course.getStudentPercentGrade(student),
                        course.getStudentLetterGrade(student));
            }
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a unique course to the system by user input
     */
    private void doSISystemAddCourse() {
        String name = "";
        do {
            System.out.print("Enter the course's name: ");
            name = input.next();
        } while (name.isEmpty() || name.isBlank());
        if (sis.hasCourseByName(name)) {
            System.out.println("ERROR: another course already has that name and grade level");
            return;
        }
        sis.addCourse(new Course(name));
        System.out.printf("Added course %s \n", name);

    }

    /*
     * EFFECTS: prints list of courses in system
     */
    private void doSISystemViewCourses() {
        if (sis.getCourses().isEmpty()) {
            System.out.println("No courses in system");
            return;
        }
        for (Course course : sis.getCourses()) {
            System.out.printf("%s\n", course.getName());
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: selects a course to work on by user input
     * enters the course level menu after selection
     */
    private void doCourseSelection() {
        if (sis.getCourses().isEmpty()) {
            System.out.println("No courses in system");
            return;
        }
        String courseName = "";
        do {
            System.out.print("Select a course to work on: ");
            courseName = input.next();
        } while (!sis.hasCourseByName(courseName));
        doCourseMenu(sis.getCourseByName(courseName));
    }

    /*
     * REQUIRES: course exists in system
     * MODIFIES: this
     * EFFECTS: processes course level commands
     */
    private void doCourseMenu(Course course) {
        String command = null;
        while (true) {
            displayCourseMenu();
            command = input.next();
            if (command.equals("sa")) {
                doCourseAddStudent(course);
            } else if (command.equals("sv")) {
                doCourseViewStudents(course);
            } else if (command.equals("ba")) {
                doCourseAddBin(course);
            } else if (command.equals("bv")) {
                doCourseViewBins(course);
            } else if (command.equals("be")) {
                doBinSelection(course);
            } else if (command.equals("q")) {
                return;
            } else {
                System.out.println("Invalid selection");
            }
        }
    }

    /*
     * EFFECTS: displays options for course level menu
     */
    private void displayCourseMenu() {
        System.out.println("Select from");
        System.out.println("\tsa -> add a student");
        System.out.println("\tsv -> view all students");
        System.out.println("\tba -> add a bin");
        System.out.println("\tbv -> view all bins");
        System.out.println("\tbe -> work on a bin");
        System.out.println("\tq -> return to main menu");
        System.out.print(commandPrompt);
    }

    /*
     * REQUIRES: course exists in system
     * EFFECTS: returns list of students not in course
     */
    private List<Student> getNotYetAdded(Course course) {
        List<Student> alreadyAdded = course.getStudents();
        List<Student> notYetAdded = new ArrayList<>();
        for (Student student : sis.getStudents()) {
            if (!alreadyAdded.contains(student)) {
                notYetAdded.add(student);
            }
        }
        return notYetAdded;
    }

    /*
     * REQUIRES: course exists in system
     * MODIFIES: course
     * EFFECTS: adds a student to the course by user input
     */
    private void doCourseAddStudent(Course course) {
        if (sis.getStudents().isEmpty()) {
            System.out.println("No students to choose from");
            return;
        }
        List<Student> notYetAdded = getNotYetAdded(course);
        if (notYetAdded.isEmpty()) {
            System.out.println("Every student in the system is in this course");
            return;
        }
        course.addStudent(chooseStudent(notYetAdded));
        System.out.println("Added student");
    }

    /*
     * REQUIRES: course exists in system
     * EFFECTS: prints out list of students in course with their averages
     */
    private void doCourseViewStudents(Course course) {
        if (course.getStudents().isEmpty()) {
            System.out.println("No students in course");
        }
        for (Student student : course.getStudents()) {
            System.out.printf("%s (%d)\t%d%%\n",
                    student.getName(),
                    student.getId(),
                    course.getStudentPercentGrade(student));
        }
    }

    /*
     * REQUIRES: course exists in system
     * MODIFIES: course
     * EFFECTS: adds a new bin to the course by user input
     */
    private void doCourseAddBin(Course course) {
        String name = "";
        double weight = -1.0;
        do {
            System.out.print("Enter the bin's name: ");
            name = input.next();
        } while (name.isEmpty() || name.isBlank());
        do {
            System.out.print("Enter the bin's weight (non-negative decimal): ");
            try {
                weight = Double.parseDouble(input.next());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, must be a valid non-negative decimal value");
                continue;
            }
        } while (weight < 0.0);
        WeightedBin bin = new WeightedBin(name, weight);
        course.addBin(bin);
        System.out.printf("Added bin %s, weight %.2f\n", bin.getName(), bin.getWeight());
    }

    /*
     * REQUIRES: course exists in system
     * EFFECTS: prints out list of bins in course
     */
    private void doCourseViewBins(Course course) {
        if (course.getBins().isEmpty()) {
            System.out.println("No bins in course");
            return;
        }
        for (WeightedBin bin : course.getBins()) {
            System.out.printf("%s\t%.2f\n", bin.getName(), bin.getWeight());
        }
    }

    /*
     * REQUIRES: course exists in system
     * MODIFIES: course
     * EFFECTS: selects a bin to work on by user input
     * enters the bin level menu after selection
     */
    private void doBinSelection(Course course) {
        if (course.getBins().isEmpty()) {
            System.out.println("No bins in course");
            return;
        }
        String binName = "";
        do {
            System.out.print("Select a bin to work on: ");
            binName = input.next();
        } while (!course.hasBinByName(binName));
        doBinMenu(course, course.getBinByName(binName));
    }

    /*
     * REQUIRES: course exists in system, bin exists in course
     * MODIFIES: bin
     * EFFECTS: processes bin level menu
     */
    private void doBinMenu(Course course, WeightedBin bin) {
        String command = null;
        while (true) {
            displayBinMenu();
            command = input.next();
            if (command.equals("av")) {
                doBinViewAssignments(bin);
            } else if (command.equals("aa")) {
                doBinAddAssignment(bin);
            } else if (command.equals("ag")) {
                doBinAddAssignmentGrade(course, bin);
            } else if (command.equals("q")) {
                return;
            } else {
                System.out.println("Invalid selection");
            }
        }
    }

    /*
     * EFFECTS: displays options of bin level menu
     */
    private void displayBinMenu() {
        System.out.println("Select from");
        System.out.println("\tav -> view all assignments");
        System.out.println("\taa -> add an assignment");
        System.out.println("\tag -> add an assignment grade");
        System.out.println("\tq -> return to course menu");
        System.out.print(commandPrompt);
    }

    /*
     * REQUIRES: bin exists in course
     * EFFECTS: prints out list of assignments in bin
     */
    private void doBinViewAssignments(WeightedBin bin) {
        if (bin.getAssignments().isEmpty()) {
            System.out.println("No assignments in bin");
            return;
        }
        for (Assignment assignment : bin.getAssignments()) {
            System.out.printf("%s (weight %.2f) avg %d%%\n",
                    assignment.getName(),
                    assignment.getWeight(),
                    (int)(assignment.getAvgGrade() * 100 + 0.5));
        }
    }

    /*
     * REQUIRES: prompt is neither blank nor empty
     * EFFECTS: returns a user given non-negative double
     */
    private double promptDoubleNonNegative(String prompt) {
        double result = -1.0;
        do {
            System.out.print(prompt);
            try {
                result = Double.parseDouble(input.next());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
            }
        } while (result < 0.0);
        return result;
    }

    /*
     * REQUIRES: prompt is neither blank nor empty
     * EFFECTS: returns a user given positive double
     */
    private double promptDoublePositive(String prompt) {
        double result = 0.0;
        do {
            System.out.print(prompt);
            try {
                result = Double.parseDouble(input.next());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
            }
        } while (result <= 0.0);
        return result;
    }

    /*
     * REQUIRES: bin exists in course
     * MODIFIES: bin
     * EFFECTS: adds an assignment to bin by user input
     */
    private void doBinAddAssignment(WeightedBin bin) {
        String name = promptString("Enter the assignment's name: ");
        double maxAttainablePoints = promptDoublePositive("Enter the assignment's max points: ");
        double weight = promptDoubleNonNegative("Enter the assignment's weight: ");
        if (bin.hasAssignmentByName(name)) {
            System.out.println("Bin already has an assignment with same name");
            return;
        }
        bin.addAssignment(new Assignment(name, maxAttainablePoints, weight));
        System.out.println("Added assignment");
    }

    /*
     * REQUIRES: course exists in system, assignment exists in bin
     * EFFECTS: returns a list of students without assignment grade
     */
    private List<Student> getNotYetGraded(Course course, Assignment assignment) {
        List<Student> notYetGraded = new ArrayList<>();
        for (Student student : course.getStudents()) {
            if (!assignment.hasStudentGrade(student)) {
                notYetGraded.add(student);
            }
        }
        return notYetGraded;
    }

    /*
     * REQUIRES: bin exists in course
     * EFFECTS: returns assignment in bin by user input
     */
    private Assignment chooseAssignment(WeightedBin bin) {
        doBinViewAssignments(bin);
        String name = "";
        do {
            System.out.print("Select assignment name from above: ");
            name = input.next();
        } while (!bin.hasAssignmentByName(name));
        return bin.getAssignmentByName(name);
    }

    /*
     * REQUIRES: course exists in system, bin exists in course
     * MODIFIES: bin
     * EFFECTS: adds a grade to an assignment in bin by user input
     */
    private void doBinAddAssignmentGrade(Course course, WeightedBin bin) {
        if (bin.getAssignments().isEmpty()) {
            System.out.println("No assignments to add a grade to");
            return;
        }
        Assignment assignment = chooseAssignment(bin);
        List<Student> notYetGraded = getNotYetGraded(course, assignment);
        if (notYetGraded.isEmpty()) {
            System.out.println("No students to add a grade to");
        }
        Student student = chooseStudent(notYetGraded);
        double points = -1.0;
        do {
            System.out.printf("Enter student's earned points (out of %f): ", assignment.getMaxAttainablePoints());
            try {
                points = Double.parseDouble(input.next());
            } catch (NumberFormatException e) {
                System.out.println("Invalid points");
            }
        } while (points < 0.0);
        assignment.addGrade(new AssignmentGrade(student, points, assignment.getMaxAttainablePoints()));
        System.out.println("Added assignment grade");
    }
}
