package cs.shoots.library.ui;

import cs.shoots.library.ui.panels.ContributorsPanel;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JPanel currentPanel;

    public MainFrame() throws HeadlessException {
        // Set the title of the main frame
        setTitle("Library Management System");

        // Set the default close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the size of the main frame
        setSize(800, 600);

        // Set the location of the main frame to the center of the screen
        setLocationRelativeTo(null);


        // Set the screen to contributors panel
        showPanel(new ContributorsPanel());
    }


    // TODO make this accessible from anywhere to show any panel

    public void showPanel(JPanel panel) {
        if (currentPanel != null) {
            remove(currentPanel);
        }
        currentPanel = panel;
        add(currentPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

}
