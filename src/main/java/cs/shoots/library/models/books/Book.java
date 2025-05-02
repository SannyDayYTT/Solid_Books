package cs.shoots.library.models.books;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.MetadataController;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.enums.OperationType;
import cs.shoots.library.models.interfaces.IBook;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class Book implements IBook {

    private final int id;
    private final Map<MetadataType, List<BookMetadata>> metadataMap = MetadataType.newMetadataMap(true);
    private final OperationType operationType;
    private String title;
    private String edition;
    private double price;
    private int quantity;
    private int pages;
    private Date publishedAt;
    private Metadata publisher;
    private Metadata section;

    public Book(int id) {
        super();
        this.id = id;
        this.operationType = OperationType.CREATE;
    }

    public Book(ResultSet resultSet, MetadataController controller) throws SQLException {
        this.id = resultSet.getInt("id");
        this.title = resultSet.getString("title");
        this.edition = resultSet.getString("edition");
        this.price = resultSet.getDouble("price");
        this.quantity = resultSet.getInt("quantity");
        this.pages = resultSet.getInt("pages");
        this.publishedAt = resultSet.getDate("publish_date");
        this.publisher = controller.getMetadataByID(MetadataType.PUBLISHER, resultSet.getInt("publisher_id"));
        this.section = controller.getMetadataByID(MetadataType.SECTION, resultSet.getInt("section_id"));
        this.operationType = OperationType.EXISTS;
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
    public List<Metadata> getMetadataList(MetadataType type) {
        return this.metadataMap.get(type).stream().map(BookMetadata::getMetadata).toList();
    }

    @Override
    public void addMetadata(Metadata metadata) {
        if (hasMetadata(metadata)) return;
        BookMetadata bookMetadata = new BookMetadata(this, metadata);
        bookMetadata.create(AppContext.getContext().getDatabase().getConnection());
        this.metadataMap.get(metadata.getType()).add(bookMetadata);
    }

    @Override
    public void removeMetadata(Metadata metadata) {
        metadataMap.get(metadata.getType()).removeIf(bookMetadata -> {
            if (bookMetadata.getMetadata().getId() == metadata.getId()) {
                bookMetadata.delete(AppContext.getContext().getDatabase().getConnection());
                return true;
            }
            return false;
        });
    }

    @Override
    public boolean hasMetadata(Metadata metadata) {
        return metadataMap.get(metadata.getType()).stream().anyMatch(bookMetadata -> bookMetadata.getMetadata().getId() == metadata.getId());
    }

    @Override
    public Metadata getSection() {
        return section;
    }

    @Override
    public void setSection(Metadata section) {
        this.section = section;
    }

    @Override
    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        this.edition = edition;
    }

    @Override
    public void read(Connection connection) throws SQLException {
        final AppContext context = AppContext.getContext();
        final MetadataController controller = context.getController("metadata");
        for (MetadataType value : MetadataType.values()) {
            if (value.relationTableName == null) continue;
            try (
                    PreparedStatement statement = connection.prepareStatement("SELECT * FROM `%s` WHERE `book_id` = ?".formatted(value.relationTableName))
            ) {
                statement.setInt(1, id);
                ResultSet resultSet = statement.executeQuery();
                List<BookMetadata> metadataList = this.metadataMap.get(value);
                while (resultSet.next()) {
                    final int id = resultSet.getInt(2);
                    final Metadata metadata = controller.getMetadataByID(value, id);
                    final BookMetadata bookMetadata = new BookMetadata(this, metadata);
                    metadataList.add(bookMetadata);
                }
                resultSet.close();
            }
        }
    }
}
