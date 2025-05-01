package cs.shoots.library.ui.panels.cart;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.common.DividedPanel;
import cs.shoots.library.ui.components.common.NormalAppBar;

public class CartPanel extends DividedPanel {
    @Override
    public void onCreate(AppContext context) {
        NormalAppBar navigationPanel = new NormalAppBar();

        navigationPanel.setTitle("Cart");
        navigationPanel.setBackListener(() -> {
            context.getFrame().switchPanel("home");
        });

        setNavigationPanel(navigationPanel);
        super.onCreate(context);
    }
}
