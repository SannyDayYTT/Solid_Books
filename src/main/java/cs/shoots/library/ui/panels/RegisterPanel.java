package cs.shoots.library.ui.panels;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.DividedPanel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
        private JButton loginButton;
        private JPanel panel = new JPanel();
        
    @Override
    public void onCreate(AppContext context){
        
        JLabel userIconLabel = new JLabel();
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
        loginButton = new JButton();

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
        questionLabel.setAlignmentY(0.0F);
        
        loginButton.setBackground(new Color(242, 242, 242));
        loginButton.setFont(new Font("Segoe UI This", 0, 14)); // NOI18N
        loginButton.setForeground(new Color(0, 0, 244));
        loginButton.setText("Login");
        loginButton.setAlignmentY(0.0F);
        loginButton.setBorderPainted(false);
        loginButton.setFocusable(false);
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                loginButtonActionPerformed(evt);
            }
        });

        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);
        panel.setBorder(LineBorder.createBlackLineBorder());
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.CENTER)
//            .addGroup(layout.createSequentialGroup()
//                .addGap(155, 155, 155)
//                .addComponent(registerButton)
//                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
//                .addContainerGap(44, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                    .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(userIconLabel, 200, 200, 200)
                        .addGap(0, 0, 0))
                    .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                            .addComponent(passwordField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 309, GroupLayout.PREFERRED_SIZE)
                            .addComponent(fullNameField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 309, GroupLayout.PREFERRED_SIZE)
                            .addComponent(emailField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 309, GroupLayout.PREFERRED_SIZE)
                            .addComponent(confPasswordField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 309, GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(110, 110, 110)
                                        .addComponent(fullNameLabel))
                                    .addGroup(layout.createSequentialGroup()
                                         .addGap(129, 129, 129)
                                        .addComponent(emailLabel))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(113, 113, 113)
                                        .addComponent(passwordLabel))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(80, 80, 80)
                                        .addComponent(confPasswordLabel)))
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 114, GroupLayout.PREFERRED_SIZE)))
                        .addGap(45, 45, 45))
                    .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(questionLabel)
                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(loginButton, GroupLayout.PREFERRED_SIZE, 78, GroupLayout.PREFERRED_SIZE)
                        .addGap(72, 72, 72))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.CENTER)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(userIconLabel, 200, 200, 200)
                .addGap(20, 20, 20)
                .addComponent(fullNameLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fullNameField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(emailLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(emailField)
                .addGap(10, 10, 10)
                .addComponent(passwordLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passwordField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(confPasswordLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(confPasswordField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
//                .addGap(18, 18, 18)
//                .addComponent(registerButton)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 100, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(questionLabel)
                    .addComponent(loginButton, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        
        addEmptyDividedElement(30);
        addDividedElement(panel, 5);
        addEmptyDividedElement(30);
        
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
    
    private void loginButtonActionPerformed(ActionEvent evt) {                                         
        // TODO add your handling code here:
    }
    
}
