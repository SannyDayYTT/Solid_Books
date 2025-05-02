package cs.shoots.library.ui.components.cart;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.CartController;
import cs.shoots.library.models.cart.CartItem;
import cs.shoots.library.utils.AppPanel;

import javax.swing.border.MatteBorder;
import java.awt.*;
import java.util.List;

public class CartBooks extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        final CartController controller = getController("cart");
        final List<CartItem> items = controller.getItems();
        GridLayout layout = new GridLayout(items.size(), 1, 0, 5);
        addCartItems();
        setLayout(layout);
        controller.addUpdateCallback(() -> rebuild(context));
    }

    @Override
    public void onRebuild(AppContext context) {
        removeAll();
        addCartItems();
    }

    private void addCartItems() {
        final CartController controller = getController("cart");
        final List<CartItem> items = controller.getItems();
        for (int i = 0; i < items.size(); i++) {
            CartItem item = items.get(i);
            CartTile tile = new CartTile(item);
            if (i != 0) {
                tile.setBorder(new MatteBorder(1, 0, 0, 0, Color.BLACK));
            }
            add(tile);
        }
    }
}
