package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;
import cs.shoots.library.models.users.Customer;
import cs.shoots.library.models.users.User;
import org.jetbrains.annotations.NotNull;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthController extends AppController {
    public AuthController(AppContext context) {
        super(context);
    }

    public User login(@NotNull String email, @NotNull String password) throws IllegalStateException {
        if (email.isEmpty() || password.isEmpty()) {
            throw new IllegalStateException("Email and password cannot be empty");
        }

        final Connection connection = getConnection();

        try (PreparedStatement statement = connection.prepareStatement("SELECT * FROM `users` WHERE `email` = ? AND `password` = ?")) {
            statement.setString(1, email);
            statement.setString(2, User.digestPassword(password));
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                // User found, proceed with login
                User currentUser = User.fromResultSet(resultSet);
                currentUser.read(connection);
                context.setUser(currentUser);
                return currentUser;
            } else {
                throw new IllegalStateException("Invalid email or password");
            }
        } catch (Exception e) {
            throw new IllegalStateException("Error during login: " + e.getMessage());
        }
    }

    public void register(@NotNull String name, @NotNull String email, @NotNull String password, @NotNull String confirmPassword) throws IllegalStateException {
        if (email.isEmpty() || password.isEmpty() || name.isEmpty() || confirmPassword.isEmpty()) {
            throw new IllegalStateException("Email, name and password cannot be empty");
        }

        if (!email.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            throw new IllegalStateException("Invalid email format");
        }

        if (!password.equals(confirmPassword)) {
            throw new IllegalStateException("Passwords do not match");
        }

        final User user = new Customer(name, email, password);
        try {
            user.create(getConnection());
            context.setUser(user);
        } catch (Exception e) {
            throw new IllegalStateException("Error during registration: " + e.getMessage());
        }
    }
}
