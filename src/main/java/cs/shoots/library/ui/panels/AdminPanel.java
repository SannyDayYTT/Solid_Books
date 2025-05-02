package cs.shoots.library.ui.panels;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.admin.AdminControlPanel;
import cs.shoots.library.ui.components.common.DividedPanel;

public class AdminPanel extends DividedPanel {
    @Override
    public void onCreate(AppContext context) {
        addEmptyDividedElement(10);
        addDividedElement(new AdminControlPanel(), 50);
        addEmptyDividedElement(10);
        super.onCreate(context);
    }
}