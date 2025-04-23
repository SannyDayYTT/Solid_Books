package cs.shoots.library.ui.panels;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class RegisterPanel extends JPanel{
    
    // Variables declaration - do not modify                     
    private final JButton registerButton;
    private final JPasswordField passwordField;
    private final JLabel passwordLabel;
    private final JLabel userIconLabel;
    private final JTextField fNameField;
    private final JLabel fNameLabel;
    private final JLabel emailLabel;
    private final JTextField emailField;
    private final JLabel confPasswordLabel;
    private final JPasswordField confPasswordField;
    // End of variables declaration  
    
    public RegisterPanel() {
        
        userIconLabel = new JLabel();
        fNameLabel = new JLabel();
        fNameField = new JTextField();
        emailLabel = new JLabel();
        emailField = new JTextField();
        passwordLabel = new JLabel();
        passwordField = new JPasswordField();
        confPasswordLabel = new JLabel();
        confPasswordField = new JPasswordField();
        registerButton = new JButton();

        setBorder(LineBorder.createBlackLineBorder());
        setAlignmentX(0.0F);
        setAlignmentY(0.0F);
        setPreferredSize(new Dimension(400, 600));

        userIconLabel.setIcon(new ImageIcon(getClass().getResource("/userIcon.png"))); // NOI18N
        userIconLabel.setDisabledIcon(new ImageIcon(getClass().getResource("/userIcon.png"))); // NOI18N

        fNameLabel.setFont(new Font("Segoe UI This", 1, 18)); // NOI18N
        fNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        fNameLabel.setText("First Name");
        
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

        GroupLayout layout = new GroupLayout(this);
        setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(155, 155, 155)
                .addComponent(registerButton)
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
                            .addComponent(fNameField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 309, GroupLayout.PREFERRED_SIZE)
                            .addComponent(emailField, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 309, GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(110, 110, 110)
                                        .addComponent(fNameLabel))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(113, 113, 113)
                                        .addComponent(passwordLabel)))
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 114, GroupLayout.PREFERRED_SIZE)))
                        .addGap(45, 45, 45))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(userIconLabel)
                .addGap(30, 30, 30)
                .addComponent(fNameLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fNameField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addComponent(emailField)
                .addGap(30, 30, 30)
                .addComponent(passwordLabel)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passwordField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(registerButton)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 100, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE))
                .addContainerGap())
        );
        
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
    
}
