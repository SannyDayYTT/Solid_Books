package cs.shoots.library.models.books;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.MetadataController;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.enums.OperationType;
import cs.shoots.library.models.interfaces.IBook;
import org.jetbrains.annotations.NotNull;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Book implements IBook {


    private final Date publishedAt;
    private OperationType operationType;
    private int id;
    private Map<MetadataType, List<BookMetadata>> metadataMap = MetadataType.newMetadataMap(true);
    private String title;
    private String edition;
    private double price;
    private int quantity;
    private int pages;
    private Metadata publisher;
    private Metadata section;

    public Book() {
        super();
        this.operationType = OperationType.CREATE;
        this.title = "";
        this.edition = "";
        this.price = 0;
        this.quantity = 0;
        this.pages = 0;
        this.publishedAt = new Date();
        this.publisher = null;
        this.section = null;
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
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    @Override
    public int getQuantity() {
        return quantity;
    }

    @Override
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    @Override
    public int getPages() {
        return pages;
    }

    @Override
    public void setPages(int pages) {
        if (pages < 0) {
            throw new IllegalArgumentException("Pages cannot be negative");
        }
        this.pages = pages;
    }

    @Override
    public Metadata getPublisher() {
        return publisher;
    }

    @Override
    public void setPublisher(Metadata publisher) {
        this.publisher = publisher;
    }

    @Override
    public List<Metadata> getMetadataList(MetadataType type) {
        return this.metadataMap.get(type).stream().filter(metadata -> metadata.getOperation() != OperationType.DELETE).map(BookMetadata::getMetadata).toList();
    }

    @Override
    public void addMetadata(Metadata metadata) {
        if (hasMetadata(metadata)) return;
        BookMetadata bookMetadata = new BookMetadata(this, metadata);
        this.metadataMap.get(metadata.getType()).add(bookMetadata);
    }

    @Override
    public void removeMetadata(Metadata metadata) {
        metadataMap.get(metadata.getType()).stream().filter(bookMetadata -> bookMetadata.getMetadata().getId() == metadata.getId()).findFirst().ifPresent(metadata1 -> metadata1.setOperation(OperationType.DELETE));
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
    public @NotNull IBook newClone() throws CloneNotSupportedException {
        return clone();
    }

    @Override
    protected IBook clone() throws CloneNotSupportedException {
        Book clone = (Book) super.clone();
        clone.operationType = this.id == 0 ? OperationType.CREATE : OperationType.EXISTS;
        clone.metadataMap = MetadataType.newMetadataMap(true);
        for (Map.Entry<MetadataType, List<BookMetadata>> entry : this.metadataMap.entrySet()) {
            MetadataType type = entry.getKey();
            List<BookMetadata> metadataList = entry.getValue();
            List<BookMetadata> clonedList = metadataList.stream().map(BookMetadata::clone).collect(Collectors.toList());
            clone.metadataMap.put(type, clonedList);
        }
        return clone;
    }

    @Override
    public Date getPublishedAt() {
        return publishedAt;
    }

    @Override
    public void create(Connection connection) throws SQLException {
        if (operationType != OperationType.CREATE) {
            throw new IllegalStateException("Book is not in a state to be created");
        }
        try (PreparedStatement statement = connection.prepareStatement("INSERT INTO `books` (`title`, `edition`, `price`, `quantity`, `pages`, `publish_date`, `publisher_id`, `section_id`) VALUES (?, ?, ?, ?, ?, ?, ?, ?)", PreparedStatement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, title);
            statement.setString(2, edition);
            statement.setDouble(3, price);
            statement.setInt(4, quantity);
            statement.setInt(5, pages);
            statement.setDate(6, new java.sql.Date(publishedAt.getTime()));
            statement.setInt(7, publisher.getId());
            statement.setInt(8, section.getId());
            statement.execute();
            final ResultSet resultSet = statement.getGeneratedKeys();
            if (resultSet.next()) {
                id = resultSet.getInt(1);
            } else {
                throw new RuntimeException("Failed to create book");
            }
            createOrDeleteMetadata(connection);
            operationType = OperationType.EXISTS;
        }
    }

    @Override
    public void read(Connection connection) throws SQLException {
        final AppContext context = AppContext.getContext();
        final MetadataController controller = context.getController("metadata");
        for (MetadataType value : MetadataType.values()) {
            if (value.relationTableName == null) continue;
            try (PreparedStatement statement = connection.prepareStatement("SELECT * FROM `%s` WHERE `book_id` = ?".formatted(value.relationTableName))) {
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

    @Override
    public void update(Connection connection) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("UPDATE `books` SET `title` = ?, `edition` = ?, `price` = ?, `quantity` = ?, `pages` = ?, `publish_date` = ?, `publisher_id` = ?, `section_id` = ? WHERE `id` = ?")) {
            statement.setString(1, title);
            statement.setString(2, edition);
            statement.setDouble(3, price);
            statement.setInt(4, quantity);
            statement.setInt(5, pages);
            statement.setDate(6, new java.sql.Date(publishedAt.getTime()));
            statement.setInt(7, publisher.getId());
            statement.setInt(8, section.getId());
            statement.setInt(9, id);
            statement.executeUpdate();
            createOrDeleteMetadata(connection);
        }
    }

    private void createOrDeleteMetadata(Connection connection) {
        for (Map.Entry<MetadataType, List<BookMetadata>> entry : metadataMap.entrySet()) {
            List<BookMetadata> metadataList = entry.getValue();
            for (BookMetadata bookMetadata : metadataList) {
                if (bookMetadata.getOperation() == OperationType.CREATE) {
                    bookMetadata.create(connection);
                } else if (bookMetadata.getOperation() == OperationType.DELETE) {
                    bookMetadata.delete(connection);
                }
            }
            metadataList.removeIf(bookMetadata -> bookMetadata.getOperation() == OperationType.DELETED);
        }
    }

    @Override
    public void delete(Connection connection) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM `books` WHERE `id` = ?")) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
