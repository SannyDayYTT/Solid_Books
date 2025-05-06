package cs.shoots.library.view.components.cart;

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
        addCartItems();
    }

    private void addCartItems() {
        final CartController controller = getController("cart");
        final List<CartItem> items = controller.getItems();
        int size = items.size();
        for (int i = 0; i < size; i++) {
            CartItem item = items.get(i);
            CartTile tile = new CartTile(item);
            if (i != 0 || i == size - 1) {
                tile.setBorder(new MatteBorder(1, 0, 0, 0, Color.BLACK));
            }
            add(tile);
        }
    }
}
