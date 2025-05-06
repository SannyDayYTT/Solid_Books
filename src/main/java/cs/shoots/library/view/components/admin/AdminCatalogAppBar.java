package cs.shoots.library.view.components.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.view.components.common.AppIcon;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class AdminCatalogAppBar extends AppPanel {

    private JComponent trailing;

    @Override
    public void onCreate(AppContext context) {
        final GroupLayout layout = new GroupLayout(this);

        AppIcon back = new AppIcon("arrow_back.png", 40, 40, () -> context.switchPanel("admin"));
        back.setBorder(BorderFactory.createEmptyBorder(2, 10, 0, 10));


        JTextField textField = createTextField();

        layout.setAutoCreateGaps(true);
        GroupLayout.ParallelGroup parallelGroup = layout.createParallelGroup();
        layout.setVerticalGroup(parallelGroup
                .addComponent(back)
                .addComponent(textField, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
        );

        GroupLayout.SequentialGroup sequentialGroup = layout.createSequentialGroup();
        layout.setHorizontalGroup(sequentialGroup
                .addComponent(back)
                .addGap(100)
                .addComponent(textField, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(200)
        );

        if (trailing != null) {
            int width = trailing.getPreferredSize().width;
            sequentialGroup.addComponent(trailing, width, width, width).addGap(24, 24, 24);
            parallelGroup.addComponent(trailing, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE);
        }

        setBorder(new MatteBorder(0, 0, 1, 0, Color.BLACK));
        setLayout(layout);
    }

    public void setTrailing(JComponent trailing) {
        this.trailing = trailing;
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
