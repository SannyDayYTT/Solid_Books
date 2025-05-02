package cs.shoots.library.ui.panels.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.admin.AdminBookCatalog;
import cs.shoots.library.ui.components.admin.AdminBookPreview;
import cs.shoots.library.ui.components.admin.AdminCatalogAppBar;
import cs.shoots.library.ui.components.common.DividedPanel;

import javax.swing.*;

public class AdminCatalogPanel extends DividedPanel {
    @Override
    public void onCreate(AppContext context) {
        setNavigationPanel(new AdminCatalogAppBar());
        AdminBookCatalog catalog = new AdminBookCatalog();
        catalog.onCreate(context);
        JScrollPane panel = new JScrollPane(catalog);
        panel.getVerticalScrollBar().setUnitIncrement(100);
        addDividedElement(panel, 2.0 / 3);
        addDividedElement(new AdminBookPreview(), 1.0 / 3);
        super.onCreate(context);
    }
}