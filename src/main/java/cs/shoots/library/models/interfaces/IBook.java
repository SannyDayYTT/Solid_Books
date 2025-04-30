package cs.shoots.library.models.interfaces;

import cs.shoots.library.models.BookMetadata;

import java.util.List;

public interface IBook {

    int getId();

    String getTitle();

    void setTitle(String title);

    double getPrice();

    void setPrice(double price);

    List<BookMetadata> getAuthors();

    void addAuthor(BookMetadata author);

    void removeAuthor(BookMetadata author);

    List<BookMetadata> getGenres();

    void addGenre(BookMetadata genre);

    void removeGenre(BookMetadata genre);

    BookMetadata getSection();

    void setSection(BookMetadata section);
}
