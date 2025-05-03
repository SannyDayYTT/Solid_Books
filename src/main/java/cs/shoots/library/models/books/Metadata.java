package cs.shoots.library.models.books;

import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.utils.interfaces.IOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Metadata implements IOperations {

    private final MetadataType type;
    private int id;
    private String value;

    public Metadata(MetadataType type, String value) {
        this.type = type;
        this.value = value;
    }

    public Metadata(MetadataType type, int id, String value) {
        this.type = type;
        this.id = id;
        this.value = value;
    }

    public int getId() {
        return id;
    }

    public String get() {
        return value;
    }

    public void set(String value) {
        this.value = value;
    }

    public MetadataType getType() {
        return type;
    }

    @Override
    public void create(Connection connection) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("INSERT INTO `%s` (`name`) VALUES (?)".formatted(type.tableName), PreparedStatement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, value);
            statement.executeUpdate();
            var resultSet = statement.getGeneratedKeys();
            if (resultSet.next()) {
                this.id = resultSet.getInt(1);
            }
        }
    }

    @Override
    public void update(Connection connection) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("UPDATE `%s` SET `name` = ? WHERE `id` = ?".formatted(type.tableName))) {
            statement.setString(1, value);
            statement.setInt(2, id);
            statement.executeUpdate();
        }
    }

    @Override
    public void delete(Connection connection) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM `%s` WHERE `id` = ?".formatted(type.tableName))) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }

    @Override
    public String toString() {
        return "BookMetadata{" +
                "id=" + id +
                ", type=" + type +
                ", value='" + value + '\'' +
                '}';
    }
}
