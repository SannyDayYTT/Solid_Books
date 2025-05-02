package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ContributorsController extends AppController {

    public ContributorsController(AppContext context) {
        super(context);
    }

    public List<String> getContributors() {
        final Connection connection = getConnection();
        try (final Statement statement = connection.createStatement()) {
            final ResultSet result = statement.executeQuery("SELECT name FROM `contributors`");
            final List<String> contributors = new ArrayList<>();

            while (result.next()) {
                final String name = result.getString("name");
                contributors.add(name);
            }

            return contributors;
        } catch (SQLException e) {
            System.out.println("Error retrieving contributors: " + e.getMessage());
        }
        return Collections.emptyList();
    }
}
