package cs.shoots.library.enums;

public enum MetadataType {
    AUTHOR("authors"),
    LANGUAGE("languages"),
    SECTION("sections"),
    GENRE("genres"),
    PUBLISHER("publishers"),
    ;

    public final String tableName;

    MetadataType(String tableName) {
        this.tableName = tableName;
    }
}
