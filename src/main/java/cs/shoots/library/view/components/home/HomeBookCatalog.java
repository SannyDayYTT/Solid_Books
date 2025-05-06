package cs.shoots.library.view.components.home;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.enums.BookFilter;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.utils.AppConstants;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.view.components.BookTile;
import cs.shoots.library.view.layouts.WrapLayout;

import java.awt.*;
import java.util.ArrayList;

public class HomeBookCatalog extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        setLayout(new WrapLayout(FlowLayout.LEADING, AppConstants.BOOK_TILE_WIDTH, AppConstants.BOOK_TILE_HEIGHT));
        final BookController controller = context.getController("books");
        controller.setFilter(BookFilter.ALL);
        controller.setGenreFilters(new ArrayList<>());
        controller.setUpdateListener(() -> rebuild(context));
        addBooks(context);
    }

    @Override
    public void onRebuild(AppContext context) {
        addBooks(context);
    }

    private void addBooks(AppContext context) {
        final BookController controller = context.getController("books");
        for (IBook book : controller.getBooks()) {
            add(new BookTile(book, controller::setSelectedBook));
        }
    }
}
