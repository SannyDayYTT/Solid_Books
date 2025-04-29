package cs.shoots.library.ui.panels;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.AppIcon;
import cs.shoots.library.ui.components.DividedPanel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.imageio.ImageIO;
import javax.swing.border.*;

public class LoginPanel extends DividedPanel {
    
    private JButton loginButton;
    private JPasswordField passwordField;
    private JTextField emailField;
    private final JPanel panel = new JPanel();
        
    @Override
    public void onCreate(AppContext context){
        
        AppIcon userIconLabel = new AppIcon("userIcon.png", 128, 128);
        JLabel emailLabel = new JLabel();
        emailField = new JTextField();
        JLabel passwordLabel = new JLabel();
        passwordField = new JPasswordField();
        loginButton = new JButton();
        JLabel questionLabel = new JLabel();
        JLabel registerLabel = new JLabel();

        setBorder(LineBorder.createBlackLineBorder());
        
        Icon userIcon = new ImageIcon(getClass().getResource("/userIcon.png"));
        userIconLabel.setIcon(userIcon);
        
        emailLabel.setFont(new Font("Segoe UI This", 1, 18)); // NOI18N
        emailLabel.setHorizontalAlignment(SwingConstants.CENTER);
        emailLabel.setText("Email");

        passwordLabel.setFont(new Font("Segoe UI This", 1, 18)); // NOI18N
        passwordLabel.setHorizontalAlignment(SwingConstants.CENTER);
        passwordLabel.setText("Password");

        passwordField.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent evt) {
                passwordFieldActionPerformed(evt);
                
            }
            
        });

        loginButton.setText("Login");
        loginButton.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent evt) {
                loginButtonActionPerformed(evt);
            }
            
        });
        
        questionLabel.setText("You Don't Have an Account?");
        
        registerLabel.setForeground(new Color(0, 0, 244));
        registerLabel.setText("Register");
        registerLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                registerLabelMouseClicked(evt);
            }
        });
        
        GroupLayout layout = new GroupLayout(panel);
        
        panel.setLayout(layout);
        panel.setBorder(LineBorder.createBlackLineBorder());
        
        layout.setHorizontalGroup(
                layout.createParallelGroup()
                        .addGroup(layout.createSequentialGroup()
                            .addGap(0,0,Short.MAX_VALUE)
                            .addComponent(userIconLabel, 128, 128, 128)
                            .addGap(0,0,Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(0,0,Short.MAX_VALUE)
                            .addComponent(emailLabel)
                            .addGap(0,0,Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(0,0,Short.MAX_VALUE)
                            .addComponent(passwordLabel)
                            .addGap(0,0,Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(0,0,Short.MAX_VALUE)
                            .addComponent(emailField, 0, 200, Short.MAX_VALUE)
                            .addGap(0,0,Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(0,0,Short.MAX_VALUE)
                            .addComponent(passwordField, 0, 200, Short.MAX_VALUE)
                            .addGap(0,0,Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(0,0,Short.MAX_VALUE)
                            .addComponent(loginButton, 0, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE)
                            .addGap(0,0,Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(0,0,Short.MAX_VALUE)
                            .addComponent(questionLabel)
                            .addGap(2)
                            .addComponent(registerLabel)
                            .addGap(0,0,Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(0,0,Short.MAX_VALUE)
                .addComponent(userIconLabel, 128, 128, 128)
                .addGap(20)
                .addComponent(emailLabel)
                .addGap(5)
                .addComponent(emailField, 0, GroupLayout.DEFAULT_SIZE, 18)
                .addGap(5)
                .addComponent(passwordLabel)
                .addGap(5)
                .addComponent(passwordField, 0, GroupLayout.DEFAULT_SIZE, 18)
                .addGap(5)
                .addComponent(loginButton, 0, 20, 20)
                .addGap(0,0,Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(questionLabel)
                        .addComponent(registerLabel))
        );
        
        addEmptyDividedElement(1);
        addDividedElement(panel, 1);
        addEmptyDividedElement(1);
        
        try{
            setBackgroundImage(ImageIO.read(getClass().getClassLoader().getResource("loginAndRegisterPagesBackground.jpg")));
        }
        catch(Exception exe){
        }
        
        super.onCreate(context);
    }                   

    private void passwordFieldActionPerformed(ActionEvent evt) {                                              
        // TODO add your handling code here:
    }
    
    private void confPasswordFieldActionPerformed(ActionEvent evt) {                                              
        // TODO add your handling code here:
    }

    private void loginButtonActionPerformed(ActionEvent evt) {                                         
        // TODO add your handling code here:
    }
    
    private void registerLabelMouseClicked(MouseEvent evt) {                                         
        getContext().switchPanel("register");
    }                                        
    
}
