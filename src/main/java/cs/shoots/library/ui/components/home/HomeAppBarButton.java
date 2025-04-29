package cs.shoots.library.ui.components.home;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class HomeAppBarButton extends JButton {

    public HomeAppBarButton(String text, Runnable runnable) {
        super(text);
        addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runnable.run();
            }
        });
    }

}
