package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;
import cs.shoots.library.models.interfaces.IBook;
import org.jetbrains.annotations.NotNull;

public class AdminController extends AppController {

    private IBook selectedBook;
    private Runnable onBookPreviewClick;

    public AdminController(AppContext context) {
        super(context);
    }

    public IBook getSelectedBook() {
        return selectedBook;
    }

    public void setSelectedBook(@NotNull IBook book) {
        this.selectedBook = book;
        if (onBookPreviewClick != null) {
            onBookPreviewClick.run();
        }
    }

    public void setOnBookPreviewClick(Runnable runnable) {
        onBookPreviewClick = runnable;
    }

    //TODO: Handle modifying book metadata

}
