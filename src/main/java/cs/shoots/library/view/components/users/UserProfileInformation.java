package cs.shoots.library.view.components.users;

import cs.shoots.library.AppContext;
import cs.shoots.library.models.users.User;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.view.components.common.AppIcon;

import javax.swing.*;

public class UserProfileInformation extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        final User user = context.getUser();

        final GroupLayout layout = new GroupLayout(this);

        final GroupLayout.SequentialGroup horizontalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup verticalGroup = layout.createParallelGroup(GroupLayout.Alignment.CENTER);
        final GroupLayout.SequentialGroup profileVerticalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup profileHorizontalGroup = layout.createParallelGroup(GroupLayout.Alignment.LEADING);
        final AppIcon userIcon = new AppIcon("userIcon.png", 128, 128);

        final JLabel profileInfo = new JLabel("User Profile");
        profileInfo.setFont(profileInfo.getFont().deriveFont(24f));
        final JLabel name = new JLabel("Name: " + user.getName());
        name.setFont(name.getFont().deriveFont(16f));
        final JLabel email = new JLabel("Email: " + user.getEmail());
        email.setFont(email.getFont().deriveFont(16f));

        profileVerticalGroup.addComponent(profileInfo).
                addComponent(name).
                addComponent(email);

        profileHorizontalGroup.addComponent(profileInfo).
                addComponent(name).
                addComponent(email);

        horizontalGroup.addComponent(userIcon).addGap(30, 30, 30).addGroup(profileHorizontalGroup);
        verticalGroup.addComponent(userIcon).addGroup(profileVerticalGroup);

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setVerticalGroup(verticalGroup);
        layout.setHorizontalGroup(horizontalGroup);

        setLayout(layout);
    }
}
