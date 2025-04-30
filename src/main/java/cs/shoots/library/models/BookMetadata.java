package cs.shoots.library.models;

import java.util.concurrent.ThreadLocalRandom;

public class BookMetadata {

    private final int id;

    private final String value;

    public BookMetadata(int id, String value) {
        this.id = id;
        this.value = value;
    }

    public static BookMetadata create(String value) {
        return new BookMetadata(ThreadLocalRandom.current().nextInt() + 2000, value);
    }

    public int getId() {
        return id;
    }

    public String getValue() {
        return value;
    }
}
