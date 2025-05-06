package cs.shoots.library.view.components.common;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.view.panels.HomePanel;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AppBar extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        final AppPanel currentPanel = context.getFrame().getCurrentPanel();
        final GroupLayout layout = new GroupLayout(this);

        AppIcon icon = new AppIcon("logo_solid_books.png", 64, 40);

        AppIcon homeIcon = new AppIcon("home.png", 40, 40, () -> context.switchPanel("home"));
        AppIcon shoppingCart = new AppIcon("cart.png", 40, 40, () -> context.switchPanel("cart"));
        AppIcon userProfile = new AppIcon("user.png", 40, 40, () -> context.switchPanel("user"));
        AppIcon logout = new AppIcon("logout.png", 32, 40, context::logout);

        JTextField textField = createTextField();

        layout.setAutoCreateGaps(true);
        GroupLayout.ParallelGroup parallelGroup = layout.createParallelGroup();
        parallelGroup
                .addComponent(icon)
                .addComponent(homeIcon);

        if (currentPanel instanceof HomePanel) {
            parallelGroup.addComponent(textField, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40);
        }
        parallelGroup
                .addComponent(shoppingCart)
                .addComponent(userProfile)
                .addComponent(logout);

        GroupLayout.SequentialGroup sequentialGroup = layout.createSequentialGroup();
        sequentialGroup.addComponent(icon)
                .addComponent(homeIcon)
                .addGap(100);
        if (currentPanel instanceof HomePanel) {
            sequentialGroup.addComponent(textField, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE);
        } else {
            sequentialGroup.addGap(0, 0, Short.MAX_VALUE);
        }
        sequentialGroup
                .addGap(100)
                .addComponent(shoppingCart)
                .addComponent(userProfile)
                .addComponent(logout);

        layout.setVerticalGroup(parallelGroup);
        layout.setHorizontalGroup(sequentialGroup);
        setBorder(new EmptyBorder(5, 10, 5, 10));
        setLayout(layout);
    }

    private @NotNull JTextField createTextField() {
        JTextField textField = new JTextField(100);
        textField.addActionListener(e -> {
            String searchText = textField.getText();
            BookController books = getController("books");
            books.setSearchQuery(searchText);
            books.updateBooks();
        });
        textField.setMargin(new Insets(0, 10, 0, 10));
        return textField;
    }
}
