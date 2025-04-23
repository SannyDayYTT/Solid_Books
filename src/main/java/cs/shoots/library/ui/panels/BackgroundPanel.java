package cs.shoots.library.ui.panels;

import javax.swing.*;
import javax.swing.border.LineBorder;

public class BackgroundPanel extends JPanel{
    
    final private JLabel backgroundPicture;
    final private RegisterPanel loginPanel;
    
    public BackgroundPanel(){
        
        setBorder(LineBorder.createBlackLineBorder());
        setLayout(null);
        
        loginPanel = new RegisterPanel();
        
        add(loginPanel);
        loginPanel.setBounds(200, 0, 400, 600);
        
        backgroundPicture = new JLabel(new ImageIcon(getClass().getResource("/loginAndRegisterPageBackground.jpg")));
        
        add(backgroundPicture);
        backgroundPicture.setBounds(0, 0, 800, 600);
        
    }
}
