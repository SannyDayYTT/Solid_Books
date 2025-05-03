package cs.shoots.library.ui.components.home;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.controllers.HomeController;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.ui.components.BookTile;
import cs.shoots.library.ui.layouts.WrapLayout;
import cs.shoots.library.utils.AppConstants;
import cs.shoots.library.utils.AppPanel;

import java.awt.*;

public class HomeBooks extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        setLayout(new WrapLayout(FlowLayout.LEADING, AppConstants.BOOK_TILE_WIDTH, AppConstants.BOOK_TILE_HEIGHT));
        addBooks(context);
    }

    @Override
    public void onRebuild(AppContext context) {
        removeAll();
        addBooks(context);
    }

    private void addBooks(AppContext context) {
        final BookController controller = context.getController("books");
        final HomeController homeController = AppContext.getContext().getController("home");
        for (IBook book : controller.getBooks()) {
            add(new BookTile(book, homeController::setSelectedBook));
        }
    }
}
