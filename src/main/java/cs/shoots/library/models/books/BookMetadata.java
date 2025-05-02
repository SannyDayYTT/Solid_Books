package cs.shoots.library.models.books;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.MetadataController;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.enums.OperationType;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.utils.interfaces.IOperations;

import java.sql.Connection;

public class BookMetadata implements IOperations {

    private final MetadataType type;
    private final Metadata metadata;
    private final IBook book;
    private OperationType operationType;

    public BookMetadata(IBook book, Metadata metadata) {
        this.book = book;
        this.type = metadata.getType();
        this.metadata = metadata;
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

    @Override
    public void create(Connection connection) {
        if (operationType == OperationType.CREATE) return;
        final AppContext context = AppContext.getContext();
        final MetadataController controller = context.getController("metadata");
        controller.addMetadata(this);
        this.operationType = OperationType.CREATE;
    }

    @Override
    public void delete(Connection connection) {
        if (operationType == OperationType.DELETE) return;
        final AppContext context = AppContext.getContext();
        final MetadataController controller = context.getController("metadata");
        controller.removeMetadata(this);
        this.operationType = OperationType.DELETE;
    }
}
