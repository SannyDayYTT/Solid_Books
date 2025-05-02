package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;
import cs.shoots.library.models.Book;
import cs.shoots.library.models.BookMetadata;
import cs.shoots.library.models.interfaces.IBook;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class BookController extends AppController {
    ThreadLocalRandom random = ThreadLocalRandom.current();
    private List<BookMetadata> genres = new ArrayList<>();
    private List<BookMetadata> authors = new ArrayList<>();
    private List<BookMetadata> sections = new ArrayList<>();

    public BookController(AppContext context) {
        super(context);
    }

    public List<IBook> getBooks() {
        final List<IBook> books = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
//            books.add(createBook(i));
        }
        return books;
    }
}
