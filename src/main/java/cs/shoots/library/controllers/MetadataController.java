package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;


public class MetadataController extends AppController {

    private final Map<MetadataType, List<Metadata>> metadataMap = MetadataType.newMetadataMap(false);

    public MetadataController(AppContext context) {
        super(context);
    }

    public void loadMetadata() {
        final Connection connection = getConnection();

        for (MetadataType value : MetadataType.values()) {
            try (
                    PreparedStatement statement = connection.prepareStatement("SELECT * FROM `%s`".formatted(value.tableName));
                    ResultSet resultSet = statement.executeQuery()
            ) {
                List<Metadata> metadataList = metadataMap.get(value);
                while (resultSet.next()) {
                    final Metadata metadata = new Metadata(
                            value,
                            resultSet.getInt("id"),
                            resultSet.getString("name")
                    );
                    metadataList.add(metadata);
                }
                System.out.println("Loaded " + metadataList.size() + " " + value.tableName + " metadata.");
            } catch (Exception e) {
                System.err.println("Error loading metadata: " + e.getMessage());
            }
        }
    }

    public List<Metadata> getMetadata(MetadataType type) {
        return metadataMap.get(type);
    }

    public Metadata getMetadataByID(MetadataType metadataType, int id) {
        return getMetadata(metadataType).stream().filter(metadata -> metadata.getId() == id).findFirst().orElse(null);
    }

    public void updateMetadata(String val, Metadata metadata) throws SQLException {
        metadata.set(val);
        metadata.update(getConnection());
    }

    public Metadata createMetadata(MetadataType type, String value) throws SQLException, IllegalStateException {
        if (hasMetadata(type, value))
            throw new IllegalStateException("Metadata already exists: " + value);
        Metadata metadata = new Metadata(type, value);
        metadata.create(getConnection());
        metadataMap.get(type).add(metadata);
        System.out.println("Created metadata: " + value);
        return metadata;
    }

    private boolean hasMetadata(MetadataType type, String value) {
        return getMetadata(type).stream().anyMatch(metadata -> metadata.get().equalsIgnoreCase(value));
    }

    public void deleteMetadata(Metadata metadata) throws SQLException {
        metadata.delete(getConnection());

    }
}
