package cs.shoots.library.models.books;

import cs.shoots.library.enums.MetadataType;

public class Metadata {

    private final int id;

    private final MetadataType type;

    private String value;

    public Metadata(MetadataType type, int id, String value) {
        this.type = type;
        this.id = id;
        this.value = value;
    }

    public int getId() {
        return id;
    }

    public String get() {
        return value;
    }

    public void set(String value) {
        this.value = value;
    }

    public MetadataType getType() {
        return type;
    }

    public void update(String value) {
        this.value = value;
        // TODO update on database too
    }

    @Override
    public String toString() {
        return "BookMetadata{" +
                "id=" + id +
                ", type=" + type +
                ", value='" + value + '\'' +
                '}';
    }
}
