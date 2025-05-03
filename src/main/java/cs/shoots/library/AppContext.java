package cs.shoots.library;

import cs.shoots.library.config.AppConfig;
import cs.shoots.library.controllers.*;
import cs.shoots.library.databases.AppDatabase;
import cs.shoots.library.models.users.User;
import cs.shoots.library.utils.interfaces.AppFrame;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

// This context saves the application state and controls the flow of the application.
public class AppContext {

    private static final AppContext context = new AppContext();
    // Application configuration
    private final AppConfig appConfig = new AppConfig();

    // Application database
    private final AppDatabase appDatabase = new AppDatabase(this);
    private final Map<String, AppController> controllers = Map.of(
            "main", new MainController(this),
            "contributors", new ContributorsController(this),
            "books", new BookController(this),
            "metadata", new MetadataController(this),
            "auth", new AuthController(this),
            "cart", new CartController(this),
            "admin", new AdminController(this)
    );

    private AppFrame appFrame;
    private User user;

    public static AppContext getContext() {
        return context;
    }

    public void initialize() throws IOException, SQLException, ClassNotFoundException {
        System.out.println("Initializing application context...");

        System.out.println("Loading configuration...");
        appConfig.loadConfig();
        System.out.println("Configuration loaded successfully.");

        System.out.println("Initializing database...");

        appDatabase.loadDatabase();

        final MetadataController controller = getController("metadata");
        System.out.println("Loading metadata...");
        controller.loadMetadata();
        System.out.println("Metadata loaded successfully.");

        System.out.println("Database initialized successfully.");
    }

    public AppConfig getConfig() {
        return appConfig;
    }

    public AppDatabase getDatabase() {
        return appDatabase;
    }

    public <T extends AppController> T getController(String name) {
        //noinspection unchecked
        return (T) controllers.get(name.toLowerCase());
    }

    public AppFrame getFrame() {
        return appFrame;
    }

    public void setFrame(AppFrame appFrame) {
        this.appFrame = appFrame;
    }

    public void switchPanel(String panel) {
        if (appFrame == null) {
            throw new IllegalStateException("App frame is not set.");
        }
        appFrame.switchPanel(panel);
    }

    public void close() throws SQLException {
        for (AppController controller : controllers.values()) {
            controller.onClose();
        }
        appDatabase.close();
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void logout() {
        this.user = null;
        appFrame.switchPanel("login");
    }
}
