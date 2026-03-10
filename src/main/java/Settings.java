import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Settings {
    private final Properties properties;

    public Settings(String settingsFile) {
        properties = new Properties();

        try (InputStream in = Settings.class.getClassLoader().getResourceAsStream(settingsFile)) {
            if (in == null) {
                throw new RuntimeException("Fișierul " + settingsFile + " nu a fost găsit în resources!");
            }
            properties.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Eroare la citirea fișierului " + settingsFile, e);
        }
    }

    public String getRepositoryType() {
        return properties.getProperty("RepositoryType");
    }

    public String getProduseFile() {
        return properties.getProperty("ProduseFile");
    }

    public String getComenziFile() {
        return properties.getProperty("ComenziFile");
    }

    public String getAppType() {
        return properties.getProperty("AppType", "gui");
    }
}