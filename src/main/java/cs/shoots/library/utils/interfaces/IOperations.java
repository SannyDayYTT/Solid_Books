package cs.shoots.library.utils.interfaces;

import java.sql.Connection;
import java.sql.SQLException;

public interface IOperations {

    default void read(Connection connection) throws SQLException {
        throw new UnsupportedOperationException("Unsupported operation");
    }

    default void create(Connection connection) throws SQLException {
        throw new UnsupportedOperationException("Unsupported operation");
    }

    default void update(Connection connection) throws SQLException {
        throw new UnsupportedOperationException("Unsupported operation");
    }

    default void delete(Connection connection) throws SQLException {
        throw new UnsupportedOperationException("Unsupported operation");
    }

    default boolean isDeleted() {
        throw new UnsupportedOperationException("Unsupported operation");
    }

    default boolean isCreated() {
        throw new UnsupportedOperationException("Unsupported operation");
    }

}
