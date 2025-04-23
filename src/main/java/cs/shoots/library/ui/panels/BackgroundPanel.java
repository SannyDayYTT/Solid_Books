package cs.shoots.library.ui.panels;

import javax.swing.*;
import javax.swing.border.LineBorder;

public class BackgroundPanel extends JPanel{
    
    final private JLabel backgroundPicture;
    
    public BackgroundPanel(){
        
        setBorder(LineBorder.createBlackLineBorder());
        
        backgroundPicture = new JLabel(new ImageIcon(getClass().getResource("/loginAndRegisterPageBackground.jpg")));
        
        add(backgroundPicture);
        add(new LoginPanel());
        
    }
}
