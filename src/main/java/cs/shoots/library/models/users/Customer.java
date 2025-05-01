package cs.shoots.library.models.users;

import cs.shoots.library.enums.UserType;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Customer extends User {
    public Customer(String name, String email, String password) {
        super(name, email, password);
    }

    public Customer(ResultSet resultSet) throws SQLException {
        super(resultSet);
    }

    @Override
    public UserType getType() {
        return UserType.CUSTOMER;
    }

    @Override
    public void read(Connection connection) {
        // Implement the read logic for Librarian
    }
}