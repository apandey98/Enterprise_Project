package config;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigManager {

    private static Properties prop = new Properties();

    static {
        try {
            // Load base config
            FileInputStream fis = new FileInputStream("src/test/resources/properties/config.properties");
            prop.load(fis);

            // Get environment (Jenkins override supported)
            String env = System.getProperty("env", prop.getProperty("env"));

            // Load env-specific config
            FileInputStream envFile = new FileInputStream(
                    "src/test/resources/properties/config-" + env + ".properties"
            );
            prop.load(envFile);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }
}