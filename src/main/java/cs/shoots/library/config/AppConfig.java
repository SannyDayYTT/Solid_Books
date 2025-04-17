package cs.shoots.library.config;

import cs.shoots.library.utils.AppConstants;
import org.yaml.snakeyaml.Yaml;

import java.io.*;
import java.nio.file.Path;
import java.util.Map;

public class AppConfig {

    private final Yaml yaml = new Yaml();
    private Map<String, Object> data;

    public void loadConfig() throws IOException {
        final Path parent = Path.of(System.getProperty("user.dir"));
        final File configurationFile = parent.resolve(AppConstants.RESOURCE_CONFIG_PATH).toFile();

        if (!configurationFile.exists()) {
            if (writeFile(configurationFile)) return;
        }

        if (!readFile(configurationFile)) {
            System.out.println("Config loaded successfully");
        } else {
            System.err.println("Unable to load the config.yaml");
        }


        System.out.println(data);

//        if (inputStream == null) return;
//        data = yaml.load(inputStream);
//        inputStream.close();
    }

    private boolean writeFile(File configurationFile) {
        try (InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream(AppConstants.RESOURCE_CONFIG_PATH_DEFAULT);
             FileOutputStream outputStream = new FileOutputStream(configurationFile)) {
            if (inputStream == null) {
                System.err.println("Unable to save config.yaml");
                return true;
            }

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            // Flush the output stream to ensure all data is written
            outputStream.flush();
        } catch (IOException exception) {
            System.err.println("Unable to write the config.yaml");
            //noinspection CallToPrintStackTrace
            exception.printStackTrace();
        }
        return false;
    }

    private boolean readFile(File configurationFile) throws IOException {

        try (InputStream inputStream = new FileInputStream(configurationFile)) {
            data = yaml.load(inputStream);
        } finally {
            if (data == null) {
                System.err.println("Unable to load the config.yaml");
            }
        }
        return false;
    }

    public Map<String, Object> getDatabase() {
        //noinspection unchecked
        return (Map<String, Object>) data.get("database");
    }
}
