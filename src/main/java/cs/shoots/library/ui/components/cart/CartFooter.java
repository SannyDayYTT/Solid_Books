package cs.shoots.library.ui.components.cart;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class CartFooter extends JPanel {

    public CartFooter() {
        final JButton checkoutButton = new JButton("Pay");
        final JButton clearButton = new JButton("Clear Cart");
        final JLabel totalLabel = new JLabel("Total: $0.00");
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
}
