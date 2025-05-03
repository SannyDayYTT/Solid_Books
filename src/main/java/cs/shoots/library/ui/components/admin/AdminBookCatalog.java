package cs.shoots.library.ui.components.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.AdminController;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.ui.components.BookTile;
import cs.shoots.library.ui.layouts.WrapLayout;
import cs.shoots.library.utils.AppConstants;
import cs.shoots.library.utils.AppPanel;

import java.awt.*;

public class AdminBookCatalog extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        setLayout(new WrapLayout(FlowLayout.LEADING, AppConstants.BOOK_TILE_WIDTH, AppConstants.BOOK_TILE_HEIGHT));
        final AdminController adminController = getController("admin");
        adminController.setOnBookRefreshClick(() -> rebuild(context));
        addBooks(context);

    }

    @Override
    public void onRebuild(AppContext context) {
        addBooks(context);
    }

    private void addBooks(AppContext context) {
        System.out.println("Rebuilding book catalog");
        final BookController controller = context.getController("books");
        for (IBook book : controller.getBooks()) {
            add(new BookTile(book, book1 -> {
                try {
                    controller.setSelectedBook(book1.newClone());
                } catch (CloneNotSupportedException e) {
                    throw new RuntimeException(e);
                }
            }));
        }
    }
}
