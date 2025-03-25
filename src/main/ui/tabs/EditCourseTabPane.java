package ui.tabs;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;

import model.Assignment;
import model.AssignmentGrade;
import model.Course;
import model.Student;
import model.WeightedBin;
import ui.SISystemAppUI;

/*
 * Class for the edit course pane
 */
public class EditCourseTabPane extends TabPane {
    private static final String GO_BACK_TO_MAIN_SCREEN = "Go back to selection";
    private static final String COURSE_CHOICE_SUBMIT = "Go";
    private static final String ADD_STUDENT_TO_COURSE = "Add student to course";
    private static final String ADD_BIN_TO_COURSE = "Add new bin";
    private static final String ADD_ASSIGNMENT_TO_COURSE = "Add new assignment";
    private static final String ADD_GRADE_TO_COURSE = "Add student grade";

    private static final String[] STUDENTS_TABLE_COLNAMES = { "Name", "Average grade" };
    private static final String[] BINS_TABLE_COLNAMES = { "Name", "Average grade" };
    private static final String[] ASSIGNMENTS_TABLE_COLNAMES = { "Bin", "Name", "Max points", "Weight" };
    private static final String[] GRADES_TABLE_COLNAMES = { "Bin", "Assignment", "Student", "Grade", "Percent" };

    private static final int CHART_WIDTH = 400;
    private static final int CHART_HEIGHT = 400;

    private Course selectedCourse;

    /*
     * EFFECTS: creates the pane
     */
    public EditCourseTabPane(SISystemAppUI controller) {
        super(controller);
        placeMainScreenComponents();
    }

    /*
     * MODIFIES: this
     * EFFECTS: places the main screen components
     */
    private void placeMainScreenComponents() {
        resetPane();
        List<Course> courses = controller.getSIS().getCourses();
        if (courses.isEmpty()) {
            add(new JLabel("There are no courses. Add them in the Courses tab."));
            return;
        }
        placeMainScreenComboBox();
    }

    /*
     * MODIFIES: this
     * EFFECTS: places the main screen course selection
     */
    private void placeMainScreenComboBox() {
        JPanel choicePanel = new JPanel();
        choicePanel.add(new JLabel("Select a course to edit:"));
        JComboBox<Course> courseComboBox = new JComboBox<>(getCourseArray());
        choicePanel.add(courseComboBox);
        JButton choiceButton = new JButton(COURSE_CHOICE_SUBMIT);
        choiceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (evt.getActionCommand().equals(COURSE_CHOICE_SUBMIT)) {
                    selectedCourse = (Course) courseComboBox.getSelectedItem();
                    placeCourseScreenComponents();
                }
            }
        });
        choicePanel.add(choiceButton);
        add(choicePanel);
    }

    /*
     * MODIFIES: this
     * EFFECTS: places the course specific pane components
     */
    private void placeCourseScreenComponents() {
        resetPane();
        JPanel coursePanel = new JPanel();
        coursePanel.setLayout(new BoxLayout(coursePanel, BoxLayout.PAGE_AXIS));
        coursePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel courseHeader = new JLabel(selectedCourse.getName());
        courseHeader.setFont(new Font("SansSerif", Font.BOLD, 20));
        coursePanel.add(courseHeader);

        coursePanel.add(getCourseScreenStudentsPanel());
        coursePanel.add(getCourseScreenBinsPanel());
        coursePanel.add(getCourseScreenAssignmentsPanel());
        coursePanel.add(getCourseScreenAssignmentGradesPanel());

        JButton goBackToMainButton = getGoBackToMainButton();
        coursePanel.add(goBackToMainButton);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setPreferredSize(new Dimension(this.getWidth(), this.getHeight()));
        scrollPane.setViewportView(coursePanel);

        add(scrollPane);
    }

    /*
     * EFFECTS: return a JButton to go back to course selection
     */
    private JButton getGoBackToMainButton() {
        JButton goBackToMainButton = new JButton(GO_BACK_TO_MAIN_SCREEN);
        goBackToMainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (evt.getActionCommand().equals(GO_BACK_TO_MAIN_SCREEN)) {
                    placeMainScreenComponents();
                }
            }
        });
        return goBackToMainButton;
    }

    /*
     * EFFECTS: returns a JPanel for course students
     */
    private JPanel getCourseScreenStudentsPanel() {
        JPanel studentsPanel = new JPanel();
        studentsPanel.setLayout(new BoxLayout(studentsPanel, BoxLayout.Y_AXIS));
        studentsPanel.add(new JLabel("Students"));

        JTable studentsTable = new NoEditTable(getStudentList(), STUDENTS_TABLE_COLNAMES);
        studentsTable.setFillsViewportHeight(true);
        JScrollPane studentsTablePane = new JScrollPane(studentsTable);
        studentsPanel.add(studentsTablePane);

        JButton addStudentButton = new JButton(ADD_STUDENT_TO_COURSE);
        studentsPanel.add(getButtonPanel(addStudentButton));
        addStudentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (evt.getActionCommand().equals(ADD_STUDENT_TO_COURSE)) {
                    addStudentToCourseDialog();
                }
            }
        });

        studentsPanel.add(getStudentsAvgChart());

        return studentsPanel;
    }

    /*
     * EFFECTS: returns a student average grade chart in a JPanel
     */
    private JPanel getStudentsAvgChart() {
        JFreeChart chart = ChartFactory.createBarChart("Averages", "Student", "Grade (%)", getStudentsAvgDataset());

        ChartPanel panel = new ChartPanel(chart) {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(CHART_WIDTH, CHART_HEIGHT);
            }
        };

        return panel;
    }

    /*
     * EFFECTS: returns a dataset for use in the student average grades chart
     */
    private CategoryDataset getStudentsAvgDataset() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Student student : selectedCourse.getStudents()) {
            dataset.addValue(selectedCourse.getStudentPercentGrade(student), student.getName(), "grade");
        }
        return dataset;
    }

    /*
     * REQUIRES: course exists in system
     * EFFECTS: returns list of students not in course
     */
    protected Student[] getNotYetAdded(Course course) {
        List<Student> alreadyAdded = course.getStudents();
        List<Student> notYetAdded = new ArrayList<>();
        for (Student student : controller.getSIS().getStudents()) {
            if (!alreadyAdded.contains(student)) {
                notYetAdded.add(student);
            }
        }

        Student[] studentArray = new Student[notYetAdded.size()];
        return notYetAdded.toArray(studentArray);
    }

    /*
     * MODIFIES: SISystemAppUI.sis
     * EFFECTS: adds a student to the course by user input through popup dialog
     */
    public void addStudentToCourseDialog() {
        Student[] notYetAdded = getNotYetAdded(selectedCourse);
        if (notYetAdded.length == 0) {
            JOptionPane.showMessageDialog(null, "Error: no students left to add", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JPanel dialogPanel = new JPanel();
        dialogPanel.setLayout(new FlowLayout());
        dialogPanel.add(new JLabel("Choose a student to add"));
        JComboBox<Student> comboBox = new JComboBox<>(notYetAdded);
        dialogPanel.add(comboBox);

        int result = JOptionPane.showConfirmDialog(null, dialogPanel,
                "Add student to course", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            selectedCourse.addStudent((Student) comboBox.getSelectedItem());
        }
        reload();
    }

    /*
     * EFFECTS: returns a JPanel for course bins
     */
    public JPanel getCourseScreenBinsPanel() {
        JPanel binsPanel = new JPanel();
        binsPanel.setLayout(new BoxLayout(binsPanel, BoxLayout.Y_AXIS));
        binsPanel.add(new JLabel("Course bins"));

        JTable binsTable = new NoEditTable(getBinsList(), BINS_TABLE_COLNAMES);
        binsTable.setFillsViewportHeight(true);
        binsPanel.add(new JScrollPane(binsTable));

        JButton addBinButton = new JButton(ADD_BIN_TO_COURSE);
        binsPanel.add(getButtonPanel(addBinButton));
        addBinButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (evt.getActionCommand().equals(ADD_BIN_TO_COURSE)) {
                    addBinToCourseDialog();
                }
            }
        });

        return binsPanel;
    }

    /*
     * MODIFIES: SISystemAppUI.sis
     * EFFECTS: adds a bin to selected course by user input through popup dialog
     */
    private void addBinToCourseDialog() {
        JTextField nameField = new JTextField(10);
        SpinnerNumberModel weightSpinner = new SpinnerNumberModel(0.0, 0.0, 1000.0, 0.1);
        JSpinner weightSpinnerField = new JSpinner(weightSpinner);
        JPanel dialogPanel = new JPanel();
        dialogPanel.setLayout(new GridLayout(2, 1));
        dialogPanel.add(fieldWithLabel("Name:", nameField));
        dialogPanel.add(fieldWithLabel("Weight:", weightSpinnerField));

        int result = JOptionPane.showConfirmDialog(null, dialogPanel, "New bin", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            addBin(nameField.getText(), weightSpinner.getNumber().doubleValue());
        }
    }

    /*
     * MODIFIES: SISystemAppUI.sis
     * EFFECTS: adds a bin to selected course
     */
    private void addBin(String name, double weight) {
        if (isStringNotFilled(name)) {
            JOptionPane.showMessageDialog(null, "Error: empty fields", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        selectedCourse.addBin(new WeightedBin(name, weight));
        reload();
    }

    /*
     * REQUIRES: selectedCourse is not null
     * EFFECTS: returns a JPanel for course assignments
     */
    private JPanel getCourseScreenAssignmentsPanel() {
        JPanel assignmentsPanel = new JPanel();
        assignmentsPanel.setLayout(new BoxLayout(assignmentsPanel, BoxLayout.Y_AXIS));
        assignmentsPanel.add(new JLabel("Course assignments"));

        JTable assignmentsTable = new NoEditTable(getAssignmentsList(), ASSIGNMENTS_TABLE_COLNAMES);
        assignmentsTable.setFillsViewportHeight(true);
        assignmentsPanel.add(new JScrollPane(assignmentsTable));

        if (!selectedCourse.getBins().isEmpty()) {
            JButton addAssignmentButton = new JButton(ADD_ASSIGNMENT_TO_COURSE);
            assignmentsPanel.add(getButtonPanel(addAssignmentButton));
            addAssignmentButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent evt) {
                    if (evt.getActionCommand().equals(ADD_ASSIGNMENT_TO_COURSE)) {
                        addAssignmentToCourseDialog();
                    }
                }
            });
        }

        return assignmentsPanel;
    }

    /*
     * MODIFIES: SISystemAppUI.sis
     * EFFECTS: adds an assignment by user input through popup dialog
     */
    private void addAssignmentToCourseDialog() {
        JTextField nameField = new JTextField(10);

        SpinnerNumberModel maxPointsSpinner = new SpinnerNumberModel(1.0, 0.0, 1000.0, 0.1);
        SpinnerNumberModel weightSpinner = new SpinnerNumberModel(1.0, 0.0, 1000.0, 0.1);
        JSpinner maxPointsSpinnerField = new JSpinner(maxPointsSpinner);
        JSpinner weightSpinnerField = new JSpinner(weightSpinner);

        JComboBox<WeightedBin> binComboBox = new JComboBox<>(getBinsArray());

        JPanel dialogPanel = new JPanel();
        dialogPanel.add(fieldWithLabel("Name:", nameField));
        dialogPanel.add(fieldWithLabel("Max points:", maxPointsSpinnerField));
        dialogPanel.add(fieldWithLabel("Weight:", weightSpinnerField));
        dialogPanel.add(fieldWithLabel("Bin:", binComboBox));

        int result = JOptionPane.showConfirmDialog(null, dialogPanel, "New assignment", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            addAssignment(nameField.getText(), maxPointsSpinner.getNumber().doubleValue(),
                    weightSpinner.getNumber().doubleValue(), (WeightedBin) binComboBox.getSelectedItem());
        }
    }

    /*
     * REQUIRES: bin belongs to selected course
     * MODIFIES: SISystemAppUI.sis
     * EFFECTS: adds an assignment to given bin
     */
    private void addAssignment(String name, double maxPoints, double weight, WeightedBin bin) {
        if (isStringNotFilled(name)) {
            JOptionPane.showMessageDialog(null, "Error: empty name", "Input error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        bin.addAssignment(new Assignment(name, maxPoints, weight));
        controller.reloadTabs();
    }

    /*
     * REQUIRES: selectedCourse is not null
     * EFFECTS: returns a JPanel for course assignment grades
     */
    private JPanel getCourseScreenAssignmentGradesPanel() {
        JPanel gradesPanel = new JPanel();
        gradesPanel.setLayout(new BoxLayout(gradesPanel, BoxLayout.Y_AXIS));
        gradesPanel.add(new JLabel("Grades"));

        JTable gradesTable = new NoEditTable(getGradesList(), GRADES_TABLE_COLNAMES);
        gradesTable.setFillsViewportHeight(true);
        gradesPanel.add(new JScrollPane(gradesTable));

        if (!selectedCourse.getBins().isEmpty()) {
            JPanel addGradePanel = new JPanel();

            JComboBox<WeightedBin> binsComboBox = new JComboBox<>(getBinsArray());
            addGradePanel.add(binsComboBox);
            JButton addGradeButton = new JButton(ADD_GRADE_TO_COURSE);
            addGradePanel.add(getButtonPanel(addGradeButton));
            addGradeButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent evt) {
                    if (evt.getActionCommand().equals(ADD_GRADE_TO_COURSE)) {
                        addGradeToCourseDialog((WeightedBin) binsComboBox.getSelectedItem());
                    }
                }
            });

            gradesPanel.add(addGradePanel);
        }

        return gradesPanel;
    }

    /*
     * REQUIRES: bin belongs to selected course
     * MODIFIES: SISystemAppUI.sis
     * EFFECTS: adds an assignment grade by user input through popup dialog
     */
    private void addGradeToCourseDialog(WeightedBin bin) {
        JComboBox<Assignment> assignmentsComboBox = new JComboBox<>(getAssignmentsArray(bin));
        JComboBox<Student> studentsComboBox = new JComboBox<>(getStudentsArray());
        SpinnerNumberModel pointsSpinner = new SpinnerNumberModel(0.0, 0.0, 1000.0, 0.1);
        JSpinner pointsSpinnerField = new JSpinner(pointsSpinner);

        JPanel dialogPanel = new JPanel();
        dialogPanel.add(fieldWithLabel("Assignment:", assignmentsComboBox));
        dialogPanel.add(fieldWithLabel("Student", studentsComboBox));
        dialogPanel.add(fieldWithLabel("Points:", pointsSpinnerField));

        int result = JOptionPane.showConfirmDialog(null, dialogPanel, "Add grade", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            addGrade((Assignment) assignmentsComboBox.getSelectedItem(),
                    (Student) studentsComboBox.getSelectedItem(),
                    pointsSpinner.getNumber().doubleValue());
        }
    }

    /*
     * REQUIRES: assignment and student belong to selected course
     * MODIFIES: SISystemAppUI.sis
     * EFFECTS: adds an assignment grade to given assignment and student, notifies user if student already has a grade
     */
    private void addGrade(Assignment assignment, Student student, double points) {
        if (assignment.hasStudentGrade(student)) {
            JOptionPane.showMessageDialog(null, "Error: student already has grade", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        assignment.addGrade(new AssignmentGrade(student, points, assignment.getMaxAttainablePoints()));
        controller.reloadTabs();
    }


    /*
     * EFFECTS: returns array of courses
     */
    private Course[] getCourseArray() {
        List<Course> courses = controller.getSIS().getCourses();
        Course[] courseArray = new Course[courses.size()];
        return courses.toArray(courseArray);
    }

    /*
     * EFFECTS: returns array of bins in selected course
     */
    private WeightedBin[] getBinsArray() {
        List<WeightedBin> bins = selectedCourse.getBins();
        WeightedBin[] binsArray = new WeightedBin[bins.size()];
        return bins.toArray(binsArray);
    }

    /*
     * EFFECTS: returns array of assignments in given bin
     */
    private Assignment[] getAssignmentsArray(WeightedBin bin) {
        List<Assignment> assignments = bin.getAssignments();
        Assignment[] assignmentsArray = new Assignment[assignments.size()];
        return assignments.toArray(assignmentsArray);
    }

    /*
     * EFFECTS: returns array of added students in selected course
     */
    private Student[] getStudentsArray() {
        List<Student> students = selectedCourse.getStudents();
        Student[] studentArray = new Student[students.size()];
        return students.toArray(studentArray);
    }

    /*
     * EFFECTS: returns rows for course student table
     */
    private String[][] getStudentList() {
        List<Student> students = selectedCourse.getStudents();
        String[][] tableArray = new String[students.size()][2];
        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            tableArray[i][0] = student.getName();
            tableArray[i][1] = Integer.toString(selectedCourse.getStudentPercentGrade(student));
        }
        return tableArray;
    }

    /*
     * EFFECTS: returns rows for course bins table
     */
    private String[][] getBinsList() {
        List<WeightedBin> bins = selectedCourse.getBins();
        String[][] tableArray = new String[bins.size()][2];
        for (int i = 0; i < bins.size(); i++) {
            WeightedBin bin = bins.get(i);
            tableArray[i][0] = bin.getName();
            tableArray[i][1] = Integer.toString((int) (bin.getAvgGrade() * 100 + 0.5));
        }
        return tableArray;
    }

    /*
     * EFFECTS: returns rows for course assignments table
     */
    private String[][] getAssignmentsList() {
        List<WeightedBin> bins = selectedCourse.getBins();
        List<String[]> assignments = new ArrayList<>();
        for (WeightedBin bin : bins) {
            for (Assignment assignment : bin.getAssignments()) {
                String[] row = new String[4];
                row[0] = bin.getName();
                row[1] = assignment.getName();
                row[2] = Double.toString(assignment.getMaxAttainablePoints());
                row[3] = Double.toString(assignment.getWeight());
                assignments.add(row);
            }
        }

        String[][] tableArray = new String[assignments.size()][3];
        return assignments.toArray(tableArray);
    }

    /*
     * EFFECTS: returns rows for course grades table
     */
    private String[][] getGradesList() {
        List<WeightedBin> bins = selectedCourse.getBins();
        List<String[]> grades = new ArrayList<>();
        for (WeightedBin bin : bins) {
            for (Assignment assignment : bin.getAssignments()) {
                for (AssignmentGrade grade : assignment.getGrades()) {
                    String[] row = new String[5];
                    row[0] = bin.getName();
                    row[1] = assignment.getName();
                    row[2] = grade.getStudent().getName();
                    row[3] = Double.toString(grade.getGrade() * 100);
                    row[4] = Integer.toString(grade.getPercentGrade());
                    grades.add(row);
                }
            }
        }

        String[][] tableArray = new String[grades.size()][5];
        return grades.toArray(tableArray);
    }

    @Override
    public void reload() {
        placeMainScreenComponents();
    }
}
