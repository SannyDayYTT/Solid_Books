package cs.shoots.library.view.components.cart;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.CartController;
import cs.shoots.library.enums.CartItemType;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.view.components.common.AppButton;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class PaymentFooter extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        final CartController controller = getController("cart");
        final JButton checkoutButton = new AppButton("Checkout", () -> this.checkout(controller));
        controller.addUpdateCallback(() -> rebuild(context));

        JLabel totalLabel = new JLabel();
        final double price = controller.getItems().stream()
                .filter(cartItem -> cartItem.type() == CartItemType.BUY)
                .map(cartItem -> cartItem.book().getPrice())
                .reduce(Double::sum)
                .orElse(0.0);

        checkoutButton.setPreferredSize(new Dimension(100, 30));

        totalLabel.setText("Total: $%#.2f".formatted(price));
        totalLabel.setPreferredSize(new Dimension(100, 30));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));

        add(totalLabel);
        add(checkoutButton);

        setLayout(new FlowLayout(FlowLayout.TRAILING));
        setBorder(new MatteBorder(2, 0, 0, 0, Color.LIGHT_GRAY));
    }

    private void checkout(CartController controller) {
        controller.processPayment();
        getContext().switchPanel("home");
    }
}
