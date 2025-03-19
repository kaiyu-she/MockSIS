package ui.tabs;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import ui.SISystemAppUI;

/*
 * Class for the home pane
 */
public class HomeTabPane extends TabPane {
    private static final String BANNER_PATH = "resources/banner.png";
    private static final String VIEW_STUDENTS = "View students";
    private static final String VIEW_COURSES = "View courses";
    
    /*
     * EFFECTS: creates the pane
     */
    public HomeTabPane(SISystemAppUI controller) {
        super(controller);
        setLayout(new GridLayout(3, 1));
        placeMessage();
        placeBannerImage();
        placeHomeButtons();
    }
    
    /*
     * MODIFIES: this
     * EFFECTS: places top header welcome text
     */
    private void placeMessage() {
        JLabel message = new JLabel("Welcome", JLabel.CENTER);
        message.setFont(new Font("SansSerif", Font.BOLD, 30));
        add(message);
    }

    /*
     * MODIFIES: this
     * EFFECTS: places banner image
     */
    private void placeBannerImage() {
        JLabel bannerLabel;
        try {
            BufferedImage bannerImage = ImageIO.read(new File(BANNER_PATH));
            bannerLabel = new JLabel(new ImageIcon(bannerImage));
        } catch (IOException e) {
            bannerLabel = new JLabel("[banner image]");
        }
        add(bannerLabel);
    }

    /*
     * MODIFIES: this
     * EFFECTS: places navigation buttons
     */
    private void placeHomeButtons() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        JButton studentsPanelButton = new JButton(VIEW_STUDENTS);
        JButton coursesPanelButton = new JButton(VIEW_COURSES);
        buttonPanel.add(studentsPanelButton);
        buttonPanel.add(coursesPanelButton);
        studentsPanelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (evt.getActionCommand().equals(VIEW_STUDENTS)) {
                    controller.getTabbedPane().setSelectedIndex(SISystemAppUI.STUDENTS_PANE_INDEX);
                }
            }
        });
        coursesPanelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (evt.getActionCommand().equals(VIEW_COURSES)) {
                    controller.getTabbedPane().setSelectedIndex(SISystemAppUI.COURSES_PANE_INDEX);
                }
            }
        });
        add(buttonPanel);
    }

    @Override
    public void reload() {
        // Nothing to reload
    }
}
