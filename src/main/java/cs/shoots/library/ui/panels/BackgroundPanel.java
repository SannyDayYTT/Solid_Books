package cs.shoots.library.ui.panels;

import javax.swing.*;
import java.awt.FlowLayout;
import javax.swing.border.LineBorder;

public class BackgroundPanel extends JPanel{
    
    public BackgroundPanel(){
        
        setSize(200,600);
        setLayout(new FlowLayout(FlowLayout.CENTER));
        setBorder(LineBorder.createBlackLineBorder());
        
        add(new LoginPanel());
        
    }
}
