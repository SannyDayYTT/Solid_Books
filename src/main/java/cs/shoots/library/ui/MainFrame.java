package cs.shoots.library.ui;

import cs.shoots.library.ui.panels.ContributorsPanel;
import cs.shoots.library.ui.panels.BackgroundPanel;

import cs.shoots.library.utils.AppFrame;
import cs.shoots.library.utils.PanelBuilder;
import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class MainFrame extends JFrame implements AppFrame {

    private JPanel currentPanel;

    private final Map<String, PanelBuilder> panels = Map.of(
            "contributors", ContributorsPanel::new,
            "login", BackgroundPanel::new
    );

    public MainFrame() throws HeadlessException {
        // Set the title of the main frame
        setTitle("Library Management System");

        // Set the default close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the size of the main frame
        setSize(1067, 600);

        // Set the location of the main frame to the center of the screen
        setLocationRelativeTo(null);


        // Set the screen to contributors panel
        switchPanel("login");
    }

    @Override
    public <T extends JPanel> T getCurrentPanel() {
        //noinspection unchecked
        return (T) currentPanel;
    }

    private void showPanel(JPanel panel) {
        if (currentPanel != null) {
            remove(currentPanel);
        }
        currentPanel = panel;
        add(currentPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    @Override
    public void switchPanel(String panel) {
        final PanelBuilder newPanel = panels.get(panel);
        if (newPanel == null) {
            throw new IllegalArgumentException("Panel not found: " + panel);
        }
        showPanel(newPanel.build());
    }
}
