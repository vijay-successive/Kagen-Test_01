package com.apitesting.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private static ConfigLoader instance;
    private final Properties properties = new Properties();

    private ConfigLoader() {
        String env = System.getProperty("env", "dev");
        String configFile = "config-" + env + ".properties";
        try (InputStream stream = getClass().getClassLoader().getResourceAsStream(configFile)) {
            if (stream == null) {
                throw new RuntimeException("Config file not found: " + configFile);
            }
            properties.load(stream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config: " + configFile, e);
        }
    }

    public static ConfigLoader getInstance() {
        if (instance == null) {
            instance = new ConfigLoader();
        }
        return instance;
    }

    public String getBaseUrl() {
        return properties.getProperty("base.url");
    }

    public String get(String key) {
        return properties.getProperty(key);
    }

    /**
     * Package-private method to reset the singleton instance.
     * Used for test isolation when tests modify the -Denv system property.
     */
    static void resetInstance() {
        instance = null;
    }
}
