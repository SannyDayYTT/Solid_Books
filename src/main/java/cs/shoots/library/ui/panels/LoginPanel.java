package cs.shoots.library.ui.panels;

//swing components import
import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

//extending JPanel because it's a panel
public class LoginPanel extends JPanel{
    
    //prototyping the needed textfields, labels and buttons, along with an icon
    private final JLabel userImageLabel, usernameLabel, passwordLabel;
    private final JTextField usernameField;
    private final JPasswordField passwordField;
    private final JButton loginButton;
    private final Icon sampleUserIcon;
    
    //constructor
    public LoginPanel(){
        
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(LineBorder.createBlackLineBorder());
        
        //initializing the components and getting the icon needed from the resources
        sampleUserIcon = new ImageIcon(getClass().getClassLoader().getResource("userIcon.png"));
        userImageLabel = new JLabel(sampleUserIcon);
        
        usernameLabel = new JLabel("Username", 0);
        usernameField = new JTextField(15);
        
        passwordLabel = new JLabel("Password", 0);
        passwordField = new JPasswordField(15);
        
        loginButton = new JButton("Login");
        
        //adding components to the panel
        add(userImageLabel);
        
        add(usernameLabel);
        add(usernameField);
        
        add(passwordLabel);
        add(passwordField);
        
        add(loginButton);
        
    }
    
}
