package ui;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.KeyStroke;
import javax.swing.WindowConstants;

import model.EventLog;
import model.Event;
import model.SISystem;
import persistence.JsonReader;
import persistence.JsonWriter;
import ui.tabs.CoursesTabPane;
import ui.tabs.EditCourseTabPane;
import ui.tabs.HomeTabPane;
import ui.tabs.StudentsTabPane;
import ui.tabs.TabPane;

public class SISystemAppUI extends JFrame {
    public static final int HOME_PANE_INDEX = 0;
    public static final int STUDENTS_PANE_INDEX = 1;
    public static final int COURSES_PANE_INDEX = 2;
    public static final int EDIT_COURSE_PANE_INDEX = 3;
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private SISystem sis;
    private static final String JSON_STORE = "./data/sis.json";
    private JsonReader reader;
    private JsonWriter writer;
    private JTabbedPane sidebar;
    private List<TabPane> tabs;

    /*
     * MODIFIES: this
     * EFFECTS: runs the SISystem UI application
     */
    public SISystemAppUI() {
        super("Student Information System");
        reader = new JsonReader(JSON_STORE);
        writer = new JsonWriter(JSON_STORE);
        // set sis to new object so that tab panes won't complain.
        // stored sis (if applicable) will load after, then panes will reload
        sis = new SISystem();

        setSize(WIDTH, HEIGHT);

        addMenu();
        addSidebar();

        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowLifeTimeListener());
        setVisible(true);
    }

    /*
     * MODIFIES: this
     * EFFECTS: loads stored SIS from local
     */
    private void loadSisWithUserPrompt() {
        if (Files.exists(Paths.get(JSON_STORE)) && promptUserLoadSis()) {
            try {
                sis = reader.read();
                return;
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "System Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /*
     * EFFECTS: returns whether the user wants to load the SIS
     */
    private boolean promptUserLoadSis() {
        int result = JOptionPane.showConfirmDialog(null, "A saved system has been detected. Would you like to load it?",
                "Load saved system", JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION; // 0 is "Yes" (first element of options array)
    }

    /*
     * EFFECTS: saves SIS to local with prompt
     */
    private void saveSisWithUserPrompt() {
        if (promptUserSaveSis()) {
            try {
                writer.writeSIS(sis);
            } catch (FileNotFoundException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "System Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /*
     * EFFECTS: returns whether the user wants to save the SIS
     */
    private boolean promptUserSaveSis() {
        int result = JOptionPane.showConfirmDialog(null, "Would you like to save the system?",
                "Save system", JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds menu bar to main window
     */
    private void addMenu() {
        JMenuBar menubar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        JMenuItem saveItem = new JMenuItem(new SaveSisAction());
        saveItem.setMnemonic(KeyEvent.VK_S);
        saveItem.setAccelerator(KeyStroke.getKeyStroke("control S"));
        fileMenu.add(saveItem);
        JMenuItem openItem = new JMenuItem(new OpenSisAction());
        openItem.setMnemonic(KeyEvent.VK_O);
        openItem.setAccelerator(KeyStroke.getKeyStroke("control O"));
        fileMenu.add(openItem);
        menubar.add(fileMenu);

        setJMenuBar(menubar);
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds sidebar to main window
     */
    private void addSidebar() {
        sidebar = new JTabbedPane();
        sidebar.setTabPlacement(JTabbedPane.LEFT);
        addTabs();
        add(sidebar);
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds tab panes and tabs to window
     */
    private void addTabs() {
        tabs = new ArrayList<>();
        addTab(new HomeTabPane(this), HOME_PANE_INDEX, "Home");
        addTab(new StudentsTabPane(this), STUDENTS_PANE_INDEX, "Students");
        addTab(new CoursesTabPane(this), COURSES_PANE_INDEX, "Courses");
        addTab(new EditCourseTabPane(this), EDIT_COURSE_PANE_INDEX, "Edit course");
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds single tab pane to window, called by addTabs
     */
    private void addTab(TabPane tabPane, int index, String title) {
        tabs.add(tabPane);
        sidebar.add(tabPane, index);
        sidebar.setTitleAt(index, title);
    }

    /*
     * MODIFIES: this
     * EFFECTS: reloads all tab panes. Meant to be called after each system change
     */
    public void reloadTabs() {
        for (TabPane tab : tabs) {
            tab.reload();
        }
    }

    /*
     * EFFECTS: returns sidebar object
     */
    public JTabbedPane getTabbedPane() {
        return sidebar;
    }

    /*
     * EFFECTS: returns SIS object
     */
    public SISystem getSIS() {
        return sis;
    }

    // Below two classes are used by menu
    private class SaveSisAction extends AbstractAction {
        public SaveSisAction() {
            super("Save");
        }

        @Override
        public void actionPerformed(ActionEvent evt) {
            try {
                writer.writeSIS(sis);
            } catch (FileNotFoundException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(),
                        "System Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class OpenSisAction extends AbstractAction {
        public OpenSisAction() {
            super("Open");
        }

        @Override
        public void actionPerformed(ActionEvent evt) {
            try {
                SISystemAppUI.this.sis = SISystemAppUI.this.reader.read();
                reloadTabs();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(),
                        "System Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /*
     * Listener for beginning and end of app runtime
     * Deals with prompting the user for opening/saving persistence file
     */
    private class WindowLifeTimeListener extends WindowAdapter {
        @Override
        public void windowOpened(WindowEvent evt) {
            loadSisWithUserPrompt();
            // reload tabs to ensure things are displayed correctly
            reloadTabs();
        }

        @Override
        public void windowClosing(WindowEvent evt) {
            saveSisWithUserPrompt();
            dispose();

            // print out log
            for (Event event : EventLog.getInstance()) {
                System.out.println(event);
            }

            System.exit(0);
        }
    }
}
