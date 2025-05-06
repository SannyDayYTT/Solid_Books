package cs.shoots.library.view.panels;

import cs.shoots.library.AppContext;
import cs.shoots.library.view.components.common.AppBar;
import cs.shoots.library.view.components.common.DividedPanel;
import cs.shoots.library.view.components.users.UserProfileInformation;

public class UserProfilePanel extends DividedPanel {

    @Override
    public void onCreate(AppContext context) {
        setNavigationPanel(new AppBar());
        addDividedElement(new UserProfileInformation(), 2.0 / 3);
        super.onCreate(context);
    }
}