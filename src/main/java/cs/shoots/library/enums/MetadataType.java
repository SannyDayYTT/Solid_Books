package cs.shoots.library.enums;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public enum MetadataType {
    AUTHOR("authors", "book_authors", "author_id"),
    LANGUAGE("languages", "book_languages", "language_id"),
    SECTION("sections"),
    GENRE("genres", "book_genres", "genre_id"),
    PUBLISHER("publishers"),
    ;

    public final String tableName;
    public final String relationTableName;
    public final String relationColumnName;

    MetadataType(String tableName) {
        this.tableName = tableName;
        this.relationTableName = null;
        this.relationColumnName = null;
    }

    MetadataType(String tableName, String relationTableName, String relationColumnName) {
        this.tableName = tableName;
        this.relationTableName = relationTableName;
        this.relationColumnName = relationColumnName;
    }

    public static <T> HashMap<MetadataType, List<T>> newMetadataMap(boolean skipNonRelational) {
        HashMap<MetadataType, List<T>> map = new HashMap<>();
        for (MetadataType value : MetadataType.values()) {
            if (skipNonRelational && value.relationTableName == null) continue;
            map.put(value, new ArrayList<>());
        }
        return map;
    }
}
