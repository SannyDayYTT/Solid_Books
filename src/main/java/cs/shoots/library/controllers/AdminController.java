package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;
import cs.shoots.library.models.interfaces.IBook;

import java.sql.SQLException;

public class AdminController extends AppController {

    public AdminController(AppContext context) {
        super(context);
    }

    public void deleteBook(IBook book) throws SQLException {
        final BookController bookController = context.getController("books");
        bookController.deleteBook(book);
        bookController.updateBooks();
    }


}
