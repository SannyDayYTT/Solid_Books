package cs.shoots.library.ui.panels;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.common.AppBar;
import cs.shoots.library.ui.components.common.DividedPanel;
import cs.shoots.library.ui.components.users.UserProfileInformation;

public class UserProfilePanel extends DividedPanel {

    @Override
    public void onCreate(AppContext context) {
        setNavigationPanel(new AppBar());

        addDividedElement(new UserProfileInformation(), 2.0 / 3);
        super.onCreate(context);
    }
}