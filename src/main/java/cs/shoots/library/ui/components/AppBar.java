package cs.shoots.library.ui.components;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AppBar extends JPanel {

    public AppBar() {
        final GroupLayout layout = new GroupLayout(this);

        AppIcon icon = new AppIcon("logo_solid_books.png", 96, 64);

        AppIcon homeIcon = new AppIcon("home.png", 64, 64);
        AppIcon shoppingCart = new AppIcon("cart.png", 64, 64);
        AppIcon userProfile = new AppIcon("user.png", 64, 64);

        TextField textField = new TextField(100);
        layout.setAutoCreateGaps(true);
        layout.setVerticalGroup(layout.createParallelGroup()
                .addComponent(icon)
                .addComponent(homeIcon)
                .addComponent(textField,  GroupLayout.Alignment.CENTER,0, GroupLayout.DEFAULT_SIZE, 40)
                .addComponent(shoppingCart)
                .addComponent(userProfile)
        );

        layout.setHorizontalGroup(layout.createSequentialGroup()
                .addComponent(icon)
                .addComponent(homeIcon)
                .addGap(100)
                .addComponent(textField,  0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(100)
                .addComponent(shoppingCart)
                .addComponent(userProfile)
        );

        setBorder(new EmptyBorder(5, 10, 5, 10));
        setLayout(layout);
    }
}
