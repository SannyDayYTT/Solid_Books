package cs.shoots.library.ui.panels;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.AppIcon;
import cs.shoots.library.ui.components.DividedPanel;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class RegisterPanel extends DividedPanel{
    
    
        private JButton registerButton;
        private JPasswordField passwordField;
        private JTextField fullNameField;
        private JLabel fullNameLabel;
        private JTextField emailField;
        private JPasswordField confPasswordField;
        private final JPanel panel = new JPanel();
        
    @Override
    public void onCreate(AppContext context){
        
        AppIcon userIconLabel = new AppIcon("userIcon.png", 128, 128);
        fullNameLabel = new JLabel();
        fullNameField = new JTextField();
        JLabel emailLabel = new JLabel();
        emailField = new JTextField();
        JLabel passwordLabel = new JLabel();
        passwordField = new JPasswordField();
        JLabel confPasswordLabel = new JLabel();
        confPasswordField = new JPasswordField();
        registerButton = new JButton();
        JLabel questionLabel = new JLabel();
        JLabel loginLabel = new JLabel();

        setBorder(LineBorder.createBlackLineBorder());
        
        Icon userIcon = new ImageIcon(getClass().getResource("/userIcon.png"));
        userIconLabel.setIcon(userIcon);

        fullNameLabel.setFont(new Font("Segoe UI This", 1, 18)); // NOI18N
        fullNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        fullNameLabel.setText("Full Name");
        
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
        
        confPasswordLabel.setFont(new Font("Segoe UI This", 1, 18)); // NOI18N
        confPasswordLabel.setHorizontalAlignment(SwingConstants.CENTER);
        confPasswordLabel.setText("Confirm Password");

        confPasswordField.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent evt) {
                confPasswordFieldActionPerformed(evt);
                
            }
        });

        registerButton.setText("Register");
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                registerButtonActionPerformed(evt);
            }
        });
        
        questionLabel.setText("You Have an Account?");
        
        loginLabel.setForeground(new Color(0, 0, 244));
        loginLabel.setText("Login");
        loginLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                loginLabelMouseClicked(evt);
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
                            .addComponent(fullNameLabel)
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
                            .addComponent(confPasswordLabel)
                            .addGap(0,0,Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(0,0,Short.MAX_VALUE)
                            .addComponent(fullNameField, 0, 200, Short.MAX_VALUE)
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
                            .addComponent(confPasswordField, 0, 200, Short.MAX_VALUE)
                            .addGap(0,0,Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(0,0,Short.MAX_VALUE)
                            .addComponent(registerButton, 0, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE)
                            .addGap(0,0,Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(0,0,Short.MAX_VALUE)
                            .addComponent(questionLabel)
                            .addGap(2)
                            .addComponent(loginLabel)
                            .addGap(0,0,Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(0,0,Short.MAX_VALUE)
                .addComponent(userIconLabel, 128, 128, 128)
                .addGap(20)
                .addComponent(fullNameLabel)
                .addGap(5)
                .addComponent(fullNameField, 0, GroupLayout.DEFAULT_SIZE, 18)
                .addGap(5)
                .addComponent(emailLabel)
                .addGap(5)
                .addComponent(emailField, 0, GroupLayout.DEFAULT_SIZE, 18)
                .addGap(5)
                .addComponent(passwordLabel)
                .addGap(5)
                .addComponent(passwordField, 0, GroupLayout.DEFAULT_SIZE, 18)
                .addGap(5)
                .addComponent(confPasswordLabel)
                .addGap(5)
                .addComponent(confPasswordField, 0, GroupLayout.DEFAULT_SIZE, 18)
                .addGap(5)
                .addComponent(registerButton, 0, 20, 20)
                .addGap(0,0,Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(questionLabel)
                        .addComponent(loginLabel))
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

    private void registerButtonActionPerformed(ActionEvent evt) {                                         
        // TODO add your handling code here:
    }
    
    private void loginLabelMouseClicked(MouseEvent evt) {                                         
        getContext().switchPanel("login");
    }
    
}
