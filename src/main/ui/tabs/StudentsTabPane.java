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
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import model.Student;
import ui.SISystemAppUI;

public class StudentsTabPane extends TabPane {
    private static final String ADD_STUDENT = "Add student";
    private static final String[] COLNAMES = { "Name", "ID" };

    public StudentsTabPane(SISystemAppUI controller) {
        super(controller);
        placeComponents();
    }

    private void placeComponents() {
        resetPane();
        setLayout(new GridLayout(3, 1));
        placeHeaderText();
        placeTable();
        placeAddStudentButton();
    }

    private void placeHeaderText() {
        JLabel headerText = new JLabel("Student information:", JLabel.CENTER);
        add(headerText);
    }

    private void placeTable() {
        JTable table = new NoEditTable(getTableRows(), COLNAMES);
        table.setFillsViewportHeight(true);
        JScrollPane studentsTablePane = new JScrollPane(table);
        add(studentsTablePane);
    }

    private String[][] getTableRows() {
        List<Student> students = controller.getSIS().getStudents();
        String[][] rows = new String[students.size()][2];
        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            rows[i][0] = student.getName();
            rows[i][1] = Integer.toString(student.getId());
        }
        return rows;
    }

    private void placeAddStudentButton() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        JButton addStudentButton = new JButton(ADD_STUDENT);
        buttonPanel.add(addStudentButton);
        addStudentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (evt.getActionCommand().equals(ADD_STUDENT)) {
                    addStudentDialog();
                }
            }
        });
        add(buttonPanel);
    }

    private void addStudentDialog() {
        JTextField nameField = new JTextField(10);
        SpinnerNumberModel idSpinner = new SpinnerNumberModel(1, 1, 10000, 1);
        JSpinner idSpinnerField = new JSpinner(idSpinner);
        JPanel dialogPanel = new JPanel();
        dialogPanel.setLayout(new GridLayout(2, 1));
        dialogPanel.add(fieldWithLabel("Name:", nameField));
        dialogPanel.add(fieldWithLabel("ID:", idSpinnerField));

        int result = JOptionPane.showConfirmDialog(null, dialogPanel,
                "New student", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            addStudent(nameField.getText(), idSpinner.getNumber().intValue());
        }
    }

    private void addStudent(String name, int id) {
        if (isStringNotFilled(name)) {
            JOptionPane.showMessageDialog(null, "Error: empty fields", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (controller.getSIS().hasStudentID(id)) {
            JOptionPane.showMessageDialog(null, "Error: id must be unique",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        controller.getSIS().addStudent(new Student(name, id));
        reload();
    }
    
    @Override
    public void reload() {
        placeComponents();
    }
}
