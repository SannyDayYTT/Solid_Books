package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.BookMetadata;
import cs.shoots.library.models.books.Metadata;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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

    public void addMetadata(BookMetadata bookMetadata) {

    }

    public void removeMetadata(BookMetadata bookMetadata) {

    }
}
