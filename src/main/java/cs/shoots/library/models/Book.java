package cs.shoots.library.models;

import cs.shoots.library.models.interfaces.IBook;

import java.util.ArrayList;
import java.util.List;

public class Book implements IBook {

    private final int id;
    private final List<BookMetadata> authors = new ArrayList<>();
    private final List<BookMetadata> genres = new ArrayList<>();
    private String title;
    private double price;
    private BookMetadata section;

    public Book(int id) {
        this.id = id;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public List<BookMetadata> getAuthors() {
        return authors;
    }

    @Override
    public void addAuthor(BookMetadata author) {
        this.authors.add(author);
    }

    @Override
    public void removeAuthor(BookMetadata author) {
        this.authors.remove(author);
    }

    @Override
    public List<BookMetadata> getGenres() {
        return genres;
    }

    @Override
    public void addGenre(BookMetadata genre) {
        this.genres.add(genre);
    }

    @Override
    public void removeGenre(BookMetadata genre) {
        this.genres.remove(genre);
    }

    @Override
    public BookMetadata getSection() {
        return section;
    }

    @Override
    public void setSection(BookMetadata section) {
        this.section = section;
    }
}
