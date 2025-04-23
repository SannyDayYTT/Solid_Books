package cs.shoots.library.databases;

import cs.shoots.library.AppContext;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;

public class AppDatabase {

    private final AppContext appContext;
    // Database connection
    private Connection connection;

    public AppDatabase(AppContext appContext) {
        this.appContext = appContext;
    }

    public void loadDatabase() throws SQLException, ClassNotFoundException {
        // connect();
    }

    private void connect() throws SQLException, ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException exception) {
            Class.forName("com.mysql.jdbc.Driver");
        }
        close();
        final Map<String, Object> config = appContext.getConfig().getDatabase();
        final String host = config.get("host").toString();
        final String port = config.get("port").toString();
        final String database = config.get("database").toString();
        final String username = config.get("username").toString();
        final String password = config.get("password").toString();
        this.connection = DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/" + database + "?autoReconnect=false&allowPublicKeyRetrieval=true&useSSL=false&useUnicode=true&characterEncoding=utf8&allowMultiQueries=true", username, password);
    }

    public Connection getConnection() {
        return connection;
    }

    public AppContext getContext() {
        return appContext;
    }

    public void close() throws SQLException {
        if (connection != null) {
            connection.close();
        }
    }
}
