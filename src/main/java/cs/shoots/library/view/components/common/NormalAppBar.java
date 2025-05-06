package cs.shoots.library.view.components.common;

import cs.shoots.library.AppContext;
import cs.shoots.library.utils.AppPanel;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class NormalAppBar extends AppPanel {

    private Runnable onBack;
    private boolean showLogout;
    private String title;


    public void setTitle(String title) {
        this.title = title;
    }

    public void showLogout(boolean showLogout) {
        this.showLogout = showLogout;
    }

    public void setBackListener(Runnable onBack) {
        this.onBack = onBack;
    }

    @Override
    public void onCreate(AppContext context) {
        final GroupLayout layout = new GroupLayout(this);
        setLayout(layout);

        final GroupLayout.SequentialGroup horizontalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup verticalGroup = layout.createParallelGroup();

        layout.setHorizontalGroup(horizontalGroup);
        layout.setVerticalGroup(verticalGroup);
        layout.setAutoCreateGaps(true);

        if (onBack != null) {
            AppIcon back = new AppIcon("arrow_back.png", 40, 40, onBack);
            back.setBorder(BorderFactory.createEmptyBorder(2, 10, 0, 10));
            horizontalGroup.addComponent(back);
            verticalGroup.addComponent(back);
        }

        if (title != null) {
            JLabel label = new JLabel(title);
            label.setFont(new Font("Arial", Font.BOLD, 20));
            label.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
            horizontalGroup.addGap(0, 0, Short.MAX_VALUE).addComponent(label, 0, 0, Short.MAX_VALUE).addGap(0, 0, Short.MAX_VALUE);
            verticalGroup.addComponent(label);
        }

        if (showLogout) {
            AppIcon logout = new AppIcon("logout.png", 32, 40, context::logout);
            logout.setBorder(BorderFactory.createEmptyBorder(2, 10, 0, 10));
            horizontalGroup.addGap(0, 0, Short.MAX_VALUE).addComponent(logout);
            verticalGroup.addComponent(logout);
        }
        setBorder(new MatteBorder(2, 0, 2, 0, Color.black));
    }

}
