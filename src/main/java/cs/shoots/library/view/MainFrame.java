package cs.shoots.library.view;

import cs.shoots.library.AppContext;
import cs.shoots.library.utils.AppConstants;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.utils.interfaces.AppFrame;
import cs.shoots.library.utils.interfaces.PanelBuilder;
import cs.shoots.library.view.panels.AdminPanel;
import cs.shoots.library.view.panels.HomePanel;
import cs.shoots.library.view.panels.UserProfilePanel;
import cs.shoots.library.view.panels.admin.AdminCatalogPanel;
import cs.shoots.library.view.panels.auth.LoginPanel;
import cs.shoots.library.view.panels.auth.RegisterPanel;
import cs.shoots.library.view.panels.cart.CartPanel;
import cs.shoots.library.view.panels.cart.PaymentPanel;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class MainFrame extends JFrame implements AppFrame {

    private final Map<String, PanelBuilder> panels = Map.of(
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
        currentPanel = panel;
        panel.onCreate(context);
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
