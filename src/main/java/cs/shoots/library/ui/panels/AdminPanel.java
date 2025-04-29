package cs.shoots.library.ui.panels;
//import cs.shoots.library.controllers.AdminController;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.DividedPanel;
import cs.shoots.library.ui.components.home.HomeAppBar;
import cs.shoots.library.ui.components.admin.*;



public class AdminPanel extends DividedPanel
{
	@Override
	public void onCreate(AppContext context) {
		setNavigationPanel(new HomeAppBar());
		addEmptyDividedElement(Short.MAX_VALUE);
		addDividedElement(new AdminControlPanel(),10);
		addEmptyDividedElement(Short.MAX_VALUE);
		super.onCreate(context);
	}
}