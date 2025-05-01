package cs.shoots.library.utils.interfaces;

import java.sql.Connection;
import java.sql.SQLException;

public interface IOperations {

    void read(Connection connection);

    void create();

    void update();

    void delete();

    boolean isDeleted();

    boolean isCreated();
}
