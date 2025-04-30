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
        this.genres = createGenres();
        this.authors = createAuthors();
        this.sections = createSections();
    }

    private List<BookMetadata> createGenres() {
        final List<BookMetadata> genres = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            genres.add(BookMetadata.create("Genre " + i));
        }
        return genres;
    }

    private List<BookMetadata> createAuthors() {
        final List<BookMetadata> authors = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            authors.add(BookMetadata.create("Author " + i));
        }
        return authors;
    }

    private List<BookMetadata> createSections() {
        final List<BookMetadata> sections = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            sections.add(BookMetadata.create("Section " + i));
        }
        return sections;
    }

    public List<IBook> getBooks() {
        final List<IBook> books = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            books.add(createBook(i));
        }
        return books;
    }

    private IBook createBook(int i) {
        final IBook book = new Book(i);

        book.setTitle("Book " + i);
        book.setPrice(i * 10 - 0.01);
        book.setSection(sections.get(i % sections.size()));

        for (int j = 0; j < random.nextInt(3) + 1; j++) {
            book.addAuthor(authors.get(random.nextInt(authors.size())));
        }

        for (int j = 0; j < random.nextInt(2) + 1; j++) {
            book.addGenre(genres.get(random.nextInt(genres.size())));
        }

        return book;
    }
}
