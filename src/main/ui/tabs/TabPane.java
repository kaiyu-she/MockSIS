package ui.tabs;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

import ui.SISystemAppUI;

/*
 * Common fields and methods for tab panes
 */
public abstract class TabPane extends JPanel {
    protected SISystemAppUI controller;

    public TabPane(SISystemAppUI controller) {
        this.controller = controller;
    }

    /*
     * MODIFIES: this
     * EFFECTS: redraws all components in the tab pane
     * called by the main UI class (reloadTabs method) when the SIS model is
     * modified
     */
    public abstract void reload();

    /*
     * MODIFIES: this
     * EFFECTS: removes all components and repaints screen. Ensures that new
     * components will be drawn properly
     */
    protected void resetPane() {
        removeAll();
        repaint();
    }

    /*
     * EFFECTS: returns a JPanel for one button
     */
    protected JPanel getButtonPanel(JButton button) {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        panel.add(button);
        return panel;
    }

    /* 
     * EFFECTS: returns whether the string is not filled in
     */
    protected boolean isStringNotFilled(String str) {
        return str.isEmpty() || str.isBlank();
    }

    /*
     * EFFECTS: returns a JPanel with a given label string and component
     */
    protected JPanel fieldWithLabel(String label, JComponent fieldComponent) {
        JPanel fieldPanel = new JPanel();
        fieldPanel.add(new JLabel(label));
        fieldPanel.add(fieldComponent);
        return fieldPanel;
    }

    /*
     * Custom JTable which doesn't allow editing
     */
    protected class NoEditTable extends JTable {
        public NoEditTable(Object[][] rowData, Object[] colNames) {
            super(rowData, colNames);
        }

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    }
}
