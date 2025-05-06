package cs.shoots.library.view.panels.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.view.components.admin.AdminBookCatalog;
import cs.shoots.library.view.components.admin.AdminBookPreview;
import cs.shoots.library.view.components.admin.AdminCatalogAppBar;
import cs.shoots.library.view.components.common.AppIcon;
import cs.shoots.library.view.components.common.DividedPanel;

import javax.swing.*;

public class AdminCatalogPanel extends DividedPanel {
    @Override
    public void onCreate(AppContext context) {
        AdminCatalogAppBar navigationPanel = new AdminCatalogAppBar();
        navigationPanel.setTrailing(new AppIcon("bookadd.png", 32, 32, () -> {
            final BookController controller = context.getController("books");
            controller.setSelectedBook(BookController.NEW_BOOK);
        }));
        setNavigationPanel(navigationPanel);
        addBookCatalog(context);
        addDividedElement(new AdminBookPreview(), 1.0 / 3);
        super.onCreate(context);
    }

    private void addBookCatalog(AppContext context) {
        AdminBookCatalog catalog = new AdminBookCatalog();
        catalog.onCreate(context);
        JScrollPane panel = new JScrollPane(catalog);
        panel.getVerticalScrollBar().setUnitIncrement(100);
        addDividedElement(panel, 2.0 / 3);
    }
}