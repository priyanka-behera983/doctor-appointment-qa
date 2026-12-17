package com.hospital.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    // Properties object stores configuration values
    private static Properties properties = new Properties();

    // Load config.properties when the class is first used
    static {

        try {

            InputStream input = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            if (input == null) {
                throw new RuntimeException(
                    "config.properties file not found");
            }

            properties.load(input);

            input.close();

        } catch (Exception e) {

            throw new RuntimeException(
                "Unable to load configuration file", e);
        }
    }

    // Read any property using its key
    public static String getProperty(String key) {

        return properties.getProperty(key);
    }

    // Get application URL
    public static String getApplicationUrl() {

        String url = properties.getProperty("app.url");

        if (url == null || url.trim().isEmpty()) {

            return ConfigReader.class
                    .getClassLoader()
                    .getResource("appointment-form.html")
                    .toExternalForm();
        }

        return url;
    }
}
