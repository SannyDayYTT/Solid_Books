package cs.shoots.library.models.books;

import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.enums.OperationType;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.utils.interfaces.IOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookMetadata implements IOperations, Cloneable {

    private final MetadataType type;
    private final Metadata metadata;
    private final IBook book;
    private OperationType operationType;

    public BookMetadata(IBook book, Metadata metadata) {
        this.book = book;
        this.type = metadata.getType();
        this.metadata = metadata;
        this.operationType = OperationType.CREATE;
    }

    public IBook getBook() {
        return book;
    }

    public MetadataType getType() {
        return type;
    }

    public Metadata getMetadata() {
        return metadata;
    }

    public OperationType getOperation() {
        return operationType;
    }

    public void setOperation(OperationType operationType) {
        this.operationType = operationType;
    }

    @Override
    public void create(Connection connection) {
        if (operationType != OperationType.CREATE) return;
        try (PreparedStatement statement = connection.prepareStatement("INSERT INTO `%s` (`book_id`, `%s`) VALUES (?, ?)".formatted(type.relationTableName, type.relationColumnName))) {
            statement.setInt(1, book.getId());
            statement.setInt(2, metadata.getId());
            statement.executeUpdate();
            this.operationType = OperationType.EXISTS;
        } catch (Exception e) {
            System.err.println("Error deleting metadata: " + e.getMessage());
        }
    }

    @Override
    public void delete(Connection connection) {
        if (operationType != OperationType.DELETE) return;
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM `%s` WHERE `book_id` = ? AND `%s`= ?".formatted(type.relationTableName, type.relationColumnName))) {
            statement.setInt(1, book.getId());
            statement.setInt(2, metadata.getId());
            statement.executeUpdate();
            this.operationType = OperationType.DELETED;
        } catch (Exception e) {
            System.err.println("Error deleting metadata: " + e.getMessage());
        }
    }

    @Override
    public BookMetadata clone() {
        try {
            BookMetadata clone = (BookMetadata) super.clone();
            clone.operationType = OperationType.EXISTS;
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
