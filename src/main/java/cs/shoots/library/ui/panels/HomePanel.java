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
        addEmptyDividedElement(5);
        addDividedElement(new HomeLeftPanel(), 10);
        addDividedElement(new HomeRightPanel(), 10);
        super.onCreate(context);
    }
}
