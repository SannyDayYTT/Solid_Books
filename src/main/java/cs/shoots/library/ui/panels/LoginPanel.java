package cs.shoots.library.ui.panels;

//swing components import
import javax.swing.*;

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
        
        //setting the panel size
        setSize(267, 600);
        
        //initializing the components and getting the icon needed from the resources
        sampleUserIcon = new ImageIcon(getClass().getClassLoader().getResource("userIcon.png"));
        userImageLabel = new JLabel(sampleUserIcon);
        
        usernameLabel = new JLabel("Username ");
        usernameField = new JTextField(100);
        
        passwordLabel = new JLabel("Password ");
        passwordField = new JPasswordField(100);
        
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
