package cs.shoots.library.ui.panels;
//import cs.shoots.library.controllers.AdminController;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.admin.AdminControlPanel;
import cs.shoots.library.ui.components.common.DividedPanel;
import cs.shoots.library.ui.components.home.HomeAppBar;

public class AdminPanel extends DividedPanel
{
	@Override
	public void onCreate(AppContext context) {
		// TODO: Fininsh Bar and other administration panels
		//setNavigationPanel(new HomeAppBar());
		addEmptyDividedElement(10);
		addDividedElement(new AdminControlPanel(),50);
		addEmptyDividedElement(10);
		super.onCreate(context);
	}
}