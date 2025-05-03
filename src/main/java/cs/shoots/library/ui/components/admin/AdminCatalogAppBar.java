package cs.shoots.library.ui.components.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.common.AppIcon;
import cs.shoots.library.utils.AppPanel;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class AdminCatalogAppBar extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        final GroupLayout layout = new GroupLayout(this);

        AppIcon back = new AppIcon("arrow_back.png", 40, 40, () -> context.switchPanel("admin"));
        back.setBorder(BorderFactory.createEmptyBorder(2, 10, 0, 10));


        JTextField textField = new JTextField(100);
        textField.setMargin(new Insets(0, 10, 0, 10));

        layout.setAutoCreateGaps(true);
        layout.setVerticalGroup(layout.createParallelGroup()
                .addComponent(back)
                .addComponent(textField, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
        );

        layout.setHorizontalGroup(layout.createSequentialGroup()
                .addComponent(back)
                .addGap(100)
                .addComponent(textField, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(200)
        );

        setBorder(new MatteBorder(0, 0, 1, 0, Color.BLACK));
        setLayout(layout);
    }
}
