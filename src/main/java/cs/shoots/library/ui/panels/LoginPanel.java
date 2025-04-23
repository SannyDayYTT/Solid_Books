package cs.shoots.library.ui.panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

public class LoginPanel extends JPanel {
    
    // Variables declaration - do not modify                     
    private final JButton loginButton;
    private final JButton registerButton;
    private final JLabel jLabel1;
    private final JPasswordField passwordField;
    private final JLabel passwordLabel;
    private final JLabel userIconLabel;
    private final JTextField usernameField;
    private final JLabel usernameLabel;
    // End of variables declaration  
    
    public LoginPanel() {
        
        userIconLabel = new JLabel();
        usernameLabel = new JLabel();
        usernameField = new JTextField();
        passwordLabel = new JLabel();
        passwordField = new JPasswordField();
        loginButton = new JButton();
        jLabel1 = new JLabel();
        registerButton = new JButton();

        setBorder(LineBorder.createBlackLineBorder());
        setAlignmentX(0.0F);
        setAlignmentY(0.0F);
        setPreferredSize(new Dimension(400, 600));

        userIconLabel.setIcon(new ImageIcon(getClass().getResource("/userIcon.png"))); // NOI18N
        userIconLabel.setDisabledIcon(new ImageIcon(getClass().getResource("/userIcon.png"))); // NOI18N

        usernameLabel.setFont(new Font("Segoe UI This", 1, 18)); // NOI18N
        usernameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        usernameLabel.setText("Username");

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

        jLabel1.setText("You Don't Have an Account?");
        jLabel1.setAlignmentY(0.0F);

        registerButton.setBackground(new Color(242, 242, 242));
        registerButton.setFont(new Font("Segoe UI This", 0, 14)); // NOI18N
        registerButton.setForeground(new Color(0, 0, 244));
        registerButton.setText("Sign Up");
        registerButton.setAlignmentY(0.0F);
        registerButton.setBorderPainted(false);
        registerButton.setFocusable(false);
        registerButton.setPreferredSize(new Dimension(80, 26));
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
                            .addComponent(usernameField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 309, GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(110, 110, 110)
                                        .addComponent(usernameLabel))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(113, 113, 113)
                                        .addComponent(passwordLabel)))
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 114, GroupLayout.PREFERRED_SIZE)))
                        .addGap(45, 45, 45))
                    .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1)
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
                .addComponent(usernameLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(usernameField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(passwordLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passwordField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(loginButton)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 100, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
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
