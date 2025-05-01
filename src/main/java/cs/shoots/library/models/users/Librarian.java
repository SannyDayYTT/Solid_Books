package cs.shoots.library.models.users;

import cs.shoots.library.enums.UserType;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Librarian extends User {
    public Librarian(ResultSet resultSet) throws SQLException {
        super(resultSet);
    }

    @Override
    public UserType getType() {
        return UserType.LIBRARIAN;
    }

    @Override
    public void read(Connection connection) {
        // Implement the read logic for Librarian
    }
}
