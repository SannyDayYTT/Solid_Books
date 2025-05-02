package cs.shoots.library.enums;

public enum BookFilter {
    ALL("books"),
    NEW_ARRIVALS("new_arrivals"),
    POPULAR("popular_books"),
    ;

    public final String tableName;

    BookFilter(String tableName) {
        this.tableName = tableName;
    }
}
