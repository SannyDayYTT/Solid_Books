package cs.shoots.library.ui.components.home;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.ui.components.BookTile;
import cs.shoots.library.ui.layouts.WrapLayout;
import cs.shoots.library.utils.AppConstants;

import javax.swing.*;
import java.awt.*;

public class HomeBooks extends JPanel {

    public HomeBooks(AppContext context) {
        setLayout(new WrapLayout(FlowLayout.LEADING, AppConstants.BOOK_TILE_WIDTH, AppConstants.BOOK_TILE_HEIGHT));

        final BookController controller = context.getController("books");

        for (IBook book : controller.getBooks()) {
            add(new BookTile(book));
        }
    }

}
