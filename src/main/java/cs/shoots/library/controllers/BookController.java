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
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookController extends AppController {

    private BookFilter filter = BookFilter.ALL;
    private List<Metadata> genreFilters = new ArrayList<>();
    private Metadata sectionFilter;
    private Runnable updateListener;

    public BookController(AppContext context) {
        super(context);
    }

    public List<IBook> getBooks() {
        final List<IBook> books = new ArrayList<>();
        final MetadataController metadataController = context.getController("metadata");
        final Connection connection = getConnection();
        String query = buildQuery();
        try (PreparedStatement statement = connection.prepareStatement(query); ResultSet resultSet = statement.executeQuery();) {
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

    private @NotNull String buildQuery() {
        String query = "SELECT * FROM `%s`".formatted(filter.tableName);
        if (filter == BookFilter.ALL) {
            if (sectionFilter != null) {
                query = "SELECT * FROM `%s` WHERE `section_id` = %s".formatted(filter.tableName, sectionFilter.getId());
            }

            if (genreFilters != null && !genreFilters.isEmpty()) {
                final String genres = genreFilters.stream().map(metadata -> String.valueOf(metadata.getId())).collect(Collectors.joining(","));
                query = "SELECT * FROM `books` LEFT JOIN `book_genres` ON `books`.id = `book_genres`.`book_id` WHERE `book_genres`.`genre_id` IN (%s)".formatted(genres);
            }
        }

        return query.formatted(filter.tableName);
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
}
