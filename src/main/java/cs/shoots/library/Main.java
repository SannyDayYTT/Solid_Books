package cs.shoots.library;

import cs.shoots.library.view.MainFrame;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Initialize the application context
            final AppContext appContext = AppContext.getContext();
            try {
                appContext.initialize();
                System.out.println("Starting application...");

                // Initialize the main frame
                final JFrame mainFrame = getFrame(appContext);

                // Set the main frame to be visible
                mainFrame.setVisible(true);
            } catch (IOException e) {
                // Handle any IO exceptions that occur during config initialization
                System.err.println("Error initializing application: " + e.getMessage());
                e.printStackTrace();
            } catch (SQLException e) {
                // Handle any SQL exceptions that occur during database initialization
                System.err.println("Error initializing database: " + e.getMessage());
                e.printStackTrace();
            } catch (Exception e) {
                // Handle any unexpected exceptions
                System.err.println("Unexpected error: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    private static @NotNull JFrame getFrame(AppContext appContext) {
        final JFrame mainFrame = new MainFrame(appContext);

        // Set the default close operation to exit the application
        mainFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                try {
                    appContext.close();
                } catch (SQLException ex) {
                    System.out.println("Unable to free resources!");
                }
                System.out.println("Application closed.");
            }
        });
        return mainFrame;
    }

}
