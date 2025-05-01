package cs.shoots.library.ui.components.cart;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.utils.AppPanel;

import javax.swing.border.MatteBorder;
import java.awt.*;
import java.util.List;

public class CartBooks extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        final BookController bookController = context.getController("books");
        final List<IBook> books = bookController.getBooks();

        for (int i = 0; i < books.size(); i++) {
            IBook book = books.get(i);
            CartTile tile = new CartTile(book);
            if (i != 0) {
                tile.setBorder(new MatteBorder(1, 0, 0, 0, Color.BLACK));
            }
            add(tile);
        }

        GridLayout layout = new GridLayout(books.size(), 1, 0, 5);

        setLayout(layout);
    }
}
