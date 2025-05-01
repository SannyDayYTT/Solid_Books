package cs.shoots.library.ui.panels;
//import cs.shoots.library.controllers.AdminController;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.admin.AdminControlPanel;
import cs.shoots.library.ui.components.common.DividedPanel;
import cs.shoots.library.ui.components.home.HomeAppBar;


public class AdminPanel extends DividedPanel {
    @Override
    public void onCreate(AppContext context) {
        setNavigationPanel(new HomeAppBar());
        addEmptyDividedElement(30);
        addDividedElement(new AdminControlPanel(), 10);
        addEmptyDividedElement(30);
        super.onCreate(context);
    }
}