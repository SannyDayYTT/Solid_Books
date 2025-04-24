package cs.shoots.library.ui.panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

public class LoginPanel extends AuthPanel {
    
    // Variables declaration - do not modify                     
    private final JButton loginButton;
    private final JButton registerButton;
    private final JLabel questionLabel;
    private final JPasswordField passwordField;
    private final JLabel passwordLabel;
    private final JLabel userIconLabel;
    private final JTextField emailField;
    private final JLabel emailLabel;
    
    // End of variables declaration  
    
    public LoginPanel() {
        
        userIconLabel = new JLabel();
        emailLabel = new JLabel();
        emailField = new JTextField();
        passwordLabel = new JLabel();
        passwordField = new JPasswordField();
        loginButton = new JButton();
        questionLabel = new JLabel();
        registerButton = new JButton();

        setBorder(LineBorder.createBlackLineBorder());
        setAlignmentX(0.0F);
        setAlignmentY(0.0F);
        setPreferredSize(new Dimension(400, 600));

        userIconLabel.setIcon(new ImageIcon(getClass().getResource("/userIcon.png"))); // NOI18N
        userIconLabel.setDisabledIcon(new ImageIcon(getClass().getResource("/userIcon.png"))); // NOI18N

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
        questionLabel.setAlignmentY(0.0F);

        registerButton.setBackground(new Color(242, 242, 242));
        registerButton.setFont(new Font("Segoe UI This", 0, 14)); // NOI18N
        registerButton.setForeground(new Color(0, 0, 244));
        registerButton.setText("Sign Up");
        registerButton.setAlignmentY(0.0F);
        registerButton.setBorderPainted(false);
        registerButton.setFocusable(false);
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                registerButtonActionPerformed(evt);
            }
        });

        GroupLayout layout = new GroupLayout(this);
        setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(loginButton)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(44, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(userIconLabel)
                        .addGap(99, 99, 99))
                    .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(passwordField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 309, GroupLayout.PREFERRED_SIZE)
                            .addComponent(emailField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 309, GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(129, 129, 129)
                                        .addComponent(emailLabel))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(113, 113, 113)
                                        .addComponent(passwordLabel)))
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 114, GroupLayout.PREFERRED_SIZE)))
                        .addGap(45, 45, 45))
                    .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(questionLabel)
                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(registerButton, GroupLayout.PREFERRED_SIZE, 78, GroupLayout.PREFERRED_SIZE)
                        .addGap(72, 72, 72))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(userIconLabel)
                .addGap(48, 48, 48)
                .addComponent(emailLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(emailField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(passwordLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passwordField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(loginButton)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 100, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(questionLabel)
                    .addComponent(registerButton, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        
    }                   

    private void passwordFieldActionPerformed(ActionEvent evt) {                                              
        // TODO add your handling code here:
    }                                             

    private void loginButtonActionPerformed(ActionEvent evt) {                                         
        // TODO add your handling code here:
    }                                        

    private void registerButtonActionPerformed(ActionEvent evt) {                                         
        // TODO add your handling code here:
    }                                        
    
}
