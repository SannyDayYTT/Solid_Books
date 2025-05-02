package cs.shoots.library.enums;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public enum MetadataType {
    AUTHOR("authors", "book_authors"),
    LANGUAGE("languages", "book_languages"),
    SECTION("sections"),
    GENRE("genres", "book_genres"),
    PUBLISHER("publishers"),
    ;

    public final String tableName;
    public final String relationTableName;

    MetadataType(String tableName) {
        this.tableName = tableName;
        this.relationTableName = null;
    }

    MetadataType(String tableName, String relationTableName) {
        this.tableName = tableName;
        this.relationTableName = relationTableName;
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
