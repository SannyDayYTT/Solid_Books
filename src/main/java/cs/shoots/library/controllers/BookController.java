package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;
import cs.shoots.library.enums.BookFilter;
import cs.shoots.library.models.books.Book;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.models.interfaces.IBook;
import org.jetbrains.annotations.NotNull;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookController extends AppController {

    public static final @NotNull IBook NEW_BOOK = new Book();
    private BookFilter filter = BookFilter.ALL;
    private List<Metadata> genreFilters = new ArrayList<>();
    private String searchQuery = "";
    private Metadata sectionFilter;
    private Runnable updateListener;
    private IBook selectedBook;
    private Runnable onBookPreviewClick;

    public BookController(AppContext context) {
        super(context);
    }

    public List<IBook> getBooks() {
        final List<IBook> books = new ArrayList<>();
        final MetadataController metadataController = context.getController("metadata");
        final Connection connection = getConnection();
        String query = buildQuery();
        try (PreparedStatement statement = connection.prepareStatement(query); ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                final IBook book = new Book(resultSet, metadataController);
                book.read(connection);
                books.add(book);
            }
        } catch (Exception e) {
            System.err.println("Error loading books: " + e.getMessage());
        }
        return books;
    }

    public void setSearchQuery(String searchQuery) {
        this.searchQuery = searchQuery;
    }

    private @NotNull String buildQuery() {
        String query = "SELECT * FROM `%s` WHERE `title` LIKE '%%%s%%'".formatted(filter.tableName, searchQuery);
        if (filter == BookFilter.ALL) {
            if (sectionFilter != null) {
                query = ("SELECT * FROM `%s` WHERE `section_id` = %s AND `title` LIKE '%%%s%%'").formatted(filter.tableName, sectionFilter.getId(), searchQuery);
            }

            if (genreFilters != null && !genreFilters.isEmpty()) {
                final String genres = genreFilters.stream().map(metadata -> String.valueOf(metadata.getId())).collect(Collectors.joining(","));
                query = "SELECT * FROM `books` LEFT JOIN `book_genres` ON `books`.id = `book_genres`.`book_id` WHERE `book_genres`.`genre_id` IN (%s) AND `title` LIKE '%%%s%%'".formatted(genres, searchQuery);
            }
        }
        return query;
    }

    public void deleteBook(IBook book) throws SQLException {
        final Connection connection = getConnection();
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM `books` WHERE `id` = ?")) {
            statement.setInt(1, book.getId());
            statement.executeUpdate();
        }
    }

    public void setFilter(BookFilter filter) {
        this.filter = filter;
        updateBooks();
    }

    public void setGenreFilters(List<Metadata> genreFilters) {
        this.sectionFilter = null;
        this.genreFilters = genreFilters;
    }

    public void setSectionFilter(Metadata sectionFilter) {
        this.genreFilters = null;
        this.sectionFilter = sectionFilter;
    }

    public void setUpdateListener(Runnable runnable) {
        this.updateListener = runnable;
    }

    public void updateBooks() {
        if (updateListener != null) {
            updateListener.run();
        }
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

    public void updateBook(IBook book) throws SQLException {
        book.update(getConnection());
    }

    public void createBook(IBook book) throws SQLException {
        book.create(getConnection());
    }
}
