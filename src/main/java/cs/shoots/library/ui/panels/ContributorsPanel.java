package cs.shoots.library.ui.panels;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.ContributorsController;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ContributorsPanel extends JPanel {

    public ContributorsPanel() {

        final AppContext context = AppContext.getContext();
        final ContributorsController controller = (ContributorsController) context.getController("contributors");
        final List<String> contributors = controller.getContributors();

        final JPanel contributorsPanel = new JPanel();

        // Add title

        final JLabel titleLabel = new JLabel("Contributors:");

        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));


        // Create a list to hold the contributors
        for (String contributor : contributors) {
            final JLabel contributorLabel = new JLabel(contributor);
            contributorsPanel.add(contributorLabel);
        }


        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        contributorsPanel.setLayout(new BoxLayout(contributorsPanel, BoxLayout.Y_AXIS));
        contributorsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titleLabel);
        add(contributorsPanel);
    }
}
