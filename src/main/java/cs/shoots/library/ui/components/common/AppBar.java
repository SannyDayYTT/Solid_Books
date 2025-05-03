package cs.shoots.library.ui.components.common;

import cs.shoots.library.AppContext;
import cs.shoots.library.utils.AppPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AppBar extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        final GroupLayout layout = new GroupLayout(this);

        AppIcon icon = new AppIcon("logo_solid_books.png", 64, 40);

        AppIcon homeIcon = new AppIcon("home.png", 40, 40, () -> context.switchPanel("home"));
        AppIcon shoppingCart = new AppIcon("cart.png", 40, 40, () -> context.switchPanel("cart"));
        AppIcon userProfile = new AppIcon("user.png", 40, 40, () -> context.switchPanel("user"));

        JTextField textField = new JTextField(100);
        textField.setMargin(new Insets(0, 10, 0, 10));

        layout.setAutoCreateGaps(true);
        layout.setVerticalGroup(layout.createParallelGroup()
                .addComponent(icon)
                .addComponent(homeIcon)
                .addComponent(textField, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
                .addComponent(shoppingCart)
                .addComponent(userProfile)
        );

        layout.setHorizontalGroup(layout.createSequentialGroup()
                .addComponent(icon)
                .addComponent(homeIcon)
                .addGap(100)
                .addComponent(textField, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(100)
                .addComponent(shoppingCart)
                .addComponent(userProfile)
        );

        setBorder(new EmptyBorder(5, 10, 5, 10));
        setLayout(layout);
    }
}
