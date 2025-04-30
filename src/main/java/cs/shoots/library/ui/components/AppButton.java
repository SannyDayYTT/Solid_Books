package cs.shoots.library.ui.components;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class AppButton extends JButton {

    public AppButton(String text, Runnable runnable) {
        super(text);
        addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runnable.run();
            }
        });
    }

}
