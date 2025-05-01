package cs.shoots.library.models.users;

import cs.shoots.library.AppContext;
import cs.shoots.library.databases.AppDatabase;
import cs.shoots.library.enums.OperationType;
import cs.shoots.library.enums.UserType;
import cs.shoots.library.models.interfaces.IUser;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Base64;
import java.util.Date;

public abstract class User implements IUser {
    public static User CURRENT_USER = null;
    private final Date createdAt;
    private final String email;
    private final String password;
    private int id;
    private String name;
    private OperationType operationType;

    public User(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.createdAt = new Date();
        this.operationType = OperationType.CREATE;
    }

    public User(ResultSet resultSet) throws SQLException {
        this.id = resultSet.getInt("id");
        this.name = resultSet.getString("name");
        this.email = resultSet.getString("email");
        this.password = resultSet.getString("password");
        this.createdAt = resultSet.getDate("created_at");
        this.operationType = OperationType.EXISTS;
    }

    public static User fromResultSet(ResultSet resultSet) throws java.sql.SQLException {
        final UserType userType = UserType.valueOf(resultSet.getString("role").toUpperCase());
        switch (userType) {
            case LIBRARIAN:
                return new Librarian(resultSet);
//            case customer:
//                return new User(resultSet.getInt("id"), userType, resultSet.getString("name"), resultSet.getString("email"), resultSet.getString("password")) {};
            default:
                throw new IllegalArgumentException("Unknown user type: " + userType);
        }
    }

    public static String digestPassword(String password) {
        try {
            String string = "kokkoro-ssh" + password;
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(string.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (NoSuchAlgorithmException exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public Date getCreatedAt() {
        return createdAt;
    }

    @Override
    public String setPassword(String password) {
        return digestPassword(password);
    }

    @Override
    public boolean comparePassword(String password) {
        return digestPassword(password).equals(this.password);
    }

    @Override
    public void create() {
        if (operationType != OperationType.CREATE)
            throw new UnsupportedOperationException("User already exists");

        final AppContext appContext = AppContext.getContext();
        final AppDatabase appDatabase = appContext.getDatabase();
        try (PreparedStatement preparedStatement = appDatabase.getConnection().prepareStatement("INSERT INTO `users` (`name`, `email`, `password`, `role`) VALUES (?, ?, ?, ?)")) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email.toLowerCase());
            preparedStatement.setString(3, password);
            preparedStatement.setString(4, getType().name().toLowerCase());

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                id = resultSet.getInt("id");
                operationType = OperationType.CREATE;
            } else {
                throw new RuntimeException("Failed to create user");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update() {
        final AppContext appContext = AppContext.getContext();
        final AppDatabase appDatabase = appContext.getDatabase();
        try (PreparedStatement preparedStatement = appDatabase.getConnection().prepareStatement("UPDATE `users` SET `name` = ?, `email` = ? WHERE `id` = ?")) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email.toLowerCase());
            preparedStatement.setInt(4, id);
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete() {
        if (operationType == OperationType.DELETE)
            throw new UnsupportedOperationException("User has been deleted");
        operationType = OperationType.DELETE;
    }

    @Override
    public boolean isDeleted() {
        return operationType == OperationType.DELETE;
    }

    @Override
    public boolean isCreated() {
        return operationType == OperationType.CREATE;
    }

    @Override
    public String toString() {
        return "User{" +
                "createdAt=" + createdAt +
                ", email='" + email + '\'' +
                ", name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}
