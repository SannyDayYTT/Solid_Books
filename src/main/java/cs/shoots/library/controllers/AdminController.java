package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;
import cs.shoots.library.models.interfaces.IBook;

import java.sql.SQLException;

public class AdminController extends AppController {

    private Runnable onBookRefreshClick;

    public AdminController(AppContext context) {
        super(context);
    }


    public void setOnBookRefreshClick(Runnable runnable) {
        onBookRefreshClick = runnable;
    }

    public void deleteBook(IBook book) throws SQLException {
        final BookController bookController = context.getController("books");
        bookController.deleteBook(book);
        onBookRefreshClick.run();
    }

    public void refreshBooks() {
        onBookRefreshClick.run();
    }

    //TODO: Handle modifying book metadata

}
