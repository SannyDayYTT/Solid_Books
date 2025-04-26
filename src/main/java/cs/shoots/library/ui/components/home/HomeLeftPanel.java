package cs.shoots.library.ui.components.home;

import javax.swing.*;
import java.awt.*;

public class HomeLeftPanel extends JPanel {

    public HomeLeftPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(new JLabel("Saleh thank you"));
        setBackground(Color.ORANGE);
    }
}
