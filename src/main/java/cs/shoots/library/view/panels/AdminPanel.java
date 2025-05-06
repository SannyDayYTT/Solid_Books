package cs.shoots.library.view.panels;

import cs.shoots.library.AppContext;
import cs.shoots.library.view.components.admin.AdminControlPanel;
import cs.shoots.library.view.components.common.DividedPanel;
import cs.shoots.library.view.components.common.NormalAppBar;

public class AdminPanel extends DividedPanel {
    @Override
    public void onCreate(AppContext context) {
        final NormalAppBar appBar = new NormalAppBar();
        appBar.showLogout(true);
        setAppBar(appBar);
        addEmptyDividedElement(10);
        addDividedElement(new AdminControlPanel(), 50);
        addEmptyDividedElement(10);
        super.onCreate(context);
    }
}