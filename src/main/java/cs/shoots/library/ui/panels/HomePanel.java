package cs.shoots.library.ui.panels;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.AppBar;
import cs.shoots.library.ui.components.DividedPanel;
import cs.shoots.library.ui.components.home.HomeAppBar;
import cs.shoots.library.ui.components.home.HomeLeftPanel;
import cs.shoots.library.ui.components.home.HomeRightPanel;

public class HomePanel extends DividedPanel {

    @Override
    public void onCreate(AppContext context) {
        setNavigationPanel(new HomeAppBar());
        setAppBar(new AppBar());
        setLeftPanel(new HomeLeftPanel());
        setRightPanel(new HomeRightPanel());
        super.onCreate(context);
    }
}
