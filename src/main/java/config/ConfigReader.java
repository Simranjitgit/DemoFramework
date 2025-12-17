package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private final static Properties properties = new Properties();   //creating object of properties so that we can access config.properties

    static {
        try (FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/config.properties")) {
            properties.load(fis);
        } catch (IOException e) {
            System.err.println("Could not load config.properties: " + e.getMessage());
            // properties remains empty; callers should handle missing values
        }
    }

    public static String getProperty(String key)
    {
        return properties.getProperty(key);
    }
}

























