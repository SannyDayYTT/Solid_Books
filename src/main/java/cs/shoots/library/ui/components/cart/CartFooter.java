package cs.shoots.library.ui.components.cart;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.CartController;
import cs.shoots.library.enums.CartItemType;
import cs.shoots.library.ui.components.common.AppButton;
import cs.shoots.library.utils.AppPanel;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class CartFooter extends AppPanel {

    private final JLabel totalLabel = new JLabel();

    @Override
    public void onCreate(AppContext context) {
        final CartController controller = getController("cart");
        final JButton checkoutButton = new JButton("Pay");
        controller.addUpdateCallback(() -> rebuild(context));

        final JButton clearButton = new AppButton("Clear Cart", () -> {
            controller.clearCart();
            controller.update();
        });

        updatePriceLabel();

        checkoutButton.setPreferredSize(new Dimension(100, 30));
        clearButton.setPreferredSize(new Dimension(100, 30));
        totalLabel.setPreferredSize(new Dimension(100, 30));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));

        add(totalLabel);
        add(clearButton);
        add(checkoutButton);

        setLayout(new FlowLayout(FlowLayout.TRAILING));
        setBorder(new MatteBorder(2, 0, 0, 0, Color.LIGHT_GRAY));
    }

    private void updatePriceLabel() {
        final CartController controller = getController("cart");
        final double price = controller.getItems().stream()
                .filter(cartItem -> cartItem.type() == CartItemType.BUY)
                .map(cartItem -> cartItem.book().getPrice())
                .reduce(Double::sum)
                .orElse(0.0);
        totalLabel.setText("Total: $%#.2f".formatted(price));
    }

    @Override
    public void onRebuild(AppContext context) {
        updatePriceLabel();
    }
}
