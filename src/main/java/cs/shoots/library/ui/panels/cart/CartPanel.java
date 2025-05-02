package cs.shoots.library.ui.panels.cart;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.CartController;
import cs.shoots.library.ui.components.cart.CartBooks;
import cs.shoots.library.ui.components.cart.CartFooter;
import cs.shoots.library.ui.components.common.DividedPanel;
import cs.shoots.library.ui.components.common.NormalAppBar;

import javax.swing.*;

public class CartPanel extends DividedPanel {
    @Override
    public void onCreate(AppContext context) {
        NormalAppBar navigationPanel = new NormalAppBar();

        navigationPanel.setTitle("Cart");
        navigationPanel.setBackListener(() -> {
            context.getFrame().switchPanel("home");
        });

        setNavigationPanel(navigationPanel);
        CartBooks view = new CartBooks();
        view.onCreate(context);
        JScrollPane panel = new JScrollPane(view);
        panel.getVerticalScrollBar().setUnitIncrement(100);
        addDividedElement(panel, 10);
        setFooter(new CartFooter());
        super.onCreate(context);
    }

    @Override
    public void onDestroy(AppContext context) {
        CartController controller = getController("cart");
        controller.clearUpdateCallbacks();
    }
}
