package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.BookMetadata;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class MetadataController extends AppController {

    private final Map<MetadataType, List<BookMetadata>> metadataMap = new HashMap<>();

    public MetadataController(AppContext context) {
        super(context);
        for (MetadataType value : MetadataType.values()) {
            metadataMap.put(value, new ArrayList<>());
        }
    }

    public void loadMetadata() {
        final Connection connection = getConnection();

        for (MetadataType value : MetadataType.values()) {
            try (
                    PreparedStatement statement = connection.prepareStatement("SELECT * FROM " + value.tableName);
                    ResultSet resultSet = statement.executeQuery()
            ) {
                List<BookMetadata> metadataList = metadataMap.get(value);
                while (resultSet.next()) {
                    final BookMetadata metadata = new BookMetadata(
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

    public List<BookMetadata> getMetadata(MetadataType type) {
        return metadataMap.get(type);
    }
}
