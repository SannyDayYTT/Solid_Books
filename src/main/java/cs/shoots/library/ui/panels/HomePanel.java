package cs.shoots.library.ui.panels;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.common.AppBar;
import cs.shoots.library.ui.components.common.DividedPanel;
import cs.shoots.library.ui.components.home.HomeAppBar;
import cs.shoots.library.ui.components.home.HomeBookPreview;
import cs.shoots.library.ui.components.home.HomeBookCatalog;

import javax.swing.*;

public class HomePanel extends DividedPanel {

    @Override
    public void onCreate(AppContext context) {
        setNavigationPanel(new AppBar());
        setAppBar(new HomeAppBar());
        HomeBookCatalog books = new HomeBookCatalog();
        books.onCreate(context);
        JScrollPane panel = new JScrollPane(books);
        panel.getVerticalScrollBar().setUnitIncrement(100);
        addDividedElement(panel, 2.0 / 3);
        addDividedElement(new HomeBookPreview(), 1.0 / 3);
        super.onCreate(context);
    }
}
