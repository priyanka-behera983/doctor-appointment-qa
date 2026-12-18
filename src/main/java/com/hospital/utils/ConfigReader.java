package com.hospital.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    static {
        try {
            InputStream input = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            // Load config.properties if available
            if (input != null) {
                properties.load(input);
                input.close();
            }

            // Environment variables override properties
            String dbUrl = System.getenv("DB_URL");
            String dbUsername = System.getenv("DB_USERNAME");
            String dbPassword = System.getenv("DB_PASSWORD");
            String dbEnabled = System.getenv("DB_ENABLED");

            if (dbUrl != null)
                properties.setProperty("db.url", dbUrl);

            if (dbUsername != null)
                properties.setProperty("db.username", dbUsername);

            if (dbPassword != null)
                properties.setProperty("db.password", dbPassword);

            if (dbEnabled != null)
                properties.setProperty("db.enabled", dbEnabled);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to load configuration file", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getApplicationUrl() {

        String url = properties.getProperty("app.url");

        if (url == null || url.trim().isEmpty()) {

            return ConfigReader.class.getClassLoader()
                    .getResource("appointment-form.html")
                    .toExternalForm();
        }

        return url;
    }
}
