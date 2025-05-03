package cs.shoots.library.ui;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.AuthController;
import cs.shoots.library.enums.UserType;
import cs.shoots.library.models.users.User;
import cs.shoots.library.ui.panels.AdminPanel;
import cs.shoots.library.ui.panels.ContributorsPanel;
import cs.shoots.library.ui.panels.HomePanel;
import cs.shoots.library.ui.panels.UserProfilePanel;
import cs.shoots.library.ui.panels.admin.AdminCatalogPanel;
import cs.shoots.library.ui.panels.auth.LoginPanel;
import cs.shoots.library.ui.panels.auth.RegisterPanel;
import cs.shoots.library.ui.panels.cart.CartPanel;
import cs.shoots.library.ui.panels.cart.PaymentPanel;
import cs.shoots.library.utils.AppConstants;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.utils.interfaces.AppFrame;
import cs.shoots.library.utils.interfaces.PanelBuilder;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class MainFrame extends JFrame implements AppFrame {

    private final Map<String, PanelBuilder> panels = Map.of(
            "contributors", ContributorsPanel::new,
            "home", HomePanel::new,
            "admin", AdminPanel::new,
            "login", LoginPanel::new,
            "register", RegisterPanel::new,
            "payment", PaymentPanel::new,
            "cart", CartPanel::new,
            "user", UserProfilePanel::new,
            "admin-catalog", AdminCatalogPanel::new
    );
    private AppPanel currentPanel;

    public MainFrame(AppContext context) throws HeadlessException {
        // Set the title of the main frame
        setTitle("Library Management System");

        // Set the default close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the size of the main frame
        setSize(AppConstants.APP_WIDTH, AppConstants.APP_HEIGHT);

        // Set the location of the main frame to the center of the screen
        setLocationRelativeTo(null);

        context.setFrame(this);

        context.<AuthController>getController("auth").login("saleh@alashoor.dev", "ssh1212");

        User user = context.getUser();
        if (user != null) {
            if (user.getType() == UserType.LIBRARIAN) {
                // Set the screen to contributors panel
                switchPanel("admin");
            } else {
                // Set the screen to payment panel
                switchPanel("user");
            }
            return;
        }

        // Set Starting Panel
        switchPanel("login");
    }

    @Override
    public <T extends AppPanel> T getCurrentPanel() {
        //noinspection unchecked
        return (T) currentPanel;
    }

    private void showPanel(AppPanel panel) {
        final AppContext context = AppContext.getContext();
        if (currentPanel != null) {
            currentPanel.onDestroy(context);
            remove(currentPanel);
        }
        panel.onCreate(context);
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
