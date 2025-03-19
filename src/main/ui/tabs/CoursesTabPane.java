package ui.tabs;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import model.Course;
import ui.SISystemAppUI;

/*
 * Class representing the Courses pane
 */
public class CoursesTabPane extends TabPane {
    private static final String ADD_COURSE = "Add course";
    private static final String[] COLNAMES = { "Name", "Average Grade" };

    /*
     * EFFECTS: creates the pane
     */
    public CoursesTabPane(SISystemAppUI controller) {
        super(controller);
        placeComponents();
    }

    /*
     * MODIFIES: this
     * EFFECTS: places components for the pane
     */
    private void placeComponents() {
        resetPane();
        setLayout(new GridLayout(3, 1));
        placeHeaderText();
        placeTable();
        placeAddCourseButton();
    }

    /*
     * MODIFIES: this
     * EFFECTS: places header text in pane
     */
    private void placeHeaderText() {
        JLabel headerText = new JLabel("Courses:", JLabel.CENTER);
        add(headerText);
    }

    /*
     * MODIFIES: this
     * EFFECTS: places courses table
     */
    private void placeTable() {
        JTable table = new NoEditTable(getTableRows(), COLNAMES);
        table.setFillsViewportHeight(true);
        JScrollPane coursesTablePane = new JScrollPane(table);
        add(coursesTablePane);
    }

    /*
     * EFFECTS: returns rows for the courses table
     */
    private Object[][] getTableRows() {
        List<Course> courses = controller.getSIS().getCourses();
        String[][] rows = new String[courses.size()][2];
        for (int i = 0; i < courses.size(); i++) {
            Course course = courses.get(i);
            rows[i][0] = course.getName();
            rows[i][1] = Integer.toString(course.getAvgPercentGrade());
        }
        return rows;
    }

    /*
     * MODIFIES: this
     * EFFECTS: places the "Add course" button
     */
    private void placeAddCourseButton() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        JButton addStudentButton = new JButton(ADD_COURSE);
        buttonPanel.add(addStudentButton);
        addStudentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (evt.getActionCommand().equals(ADD_COURSE)) {
                    addCourseDialog();
                }
            } 
        });
        add(buttonPanel);
    }

    /*
     * MODIFIES: SISystemAppUI.sis
     * EFFECTS: displays dialog to add course
     */
    private void addCourseDialog() {
        JTextField nameField = new JTextField(10);
        JPanel dialogPanel = new JPanel();
        dialogPanel.add(new JLabel("Name:"));
        dialogPanel.add(nameField);
        int result = JOptionPane.showConfirmDialog(null, dialogPanel,
                "New course", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            addCourse(nameField.getText());
        }
    }

    /*
     * MODIFIES: SISystemAppUI.sis
     * EFFECTS: adds course from user input
     */
    private void addCourse(String name) {
        if (name.isEmpty() || name.isBlank()) {
            JOptionPane.showMessageDialog(null, "Error: empty field", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        controller.getSIS().addCourse(new Course(name));
        controller.reloadTabs();
    }

    @Override
    public void reload() {
        placeComponents();
    }
}
