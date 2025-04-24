package cs.shoots.library;

import cs.shoots.library.config.AppConfig;
import cs.shoots.library.controllers.AppController;
import cs.shoots.library.controllers.ContributorsController;
import cs.shoots.library.controllers.MainController;
import cs.shoots.library.databases.AppDatabase;
import cs.shoots.library.utils.AppFrame;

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

    private AppFrame appFrame;

    // ALl the controllers

    private final Map<String, AppController> controllers = Map.of(
            "main", new MainController(this),
            "contributors", new ContributorsController(this)
    );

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

        System.out.println("Database initialized successfully.");
    }

    public AppConfig getConfig() {
        return appConfig;
    }

    public AppDatabase getDatabase() {
        return appDatabase;
    }

    public AppController getController(String name) {
        return controllers.get(name.toLowerCase());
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
}
