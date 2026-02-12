package com.issuetracker.config;

import com.issuetracker.util.PropertiesLoader;

import java.util.Properties;

public class AppConfig {

    private static final String CONFIG_FILE = "config.properties";

    private static final Properties properties =
            PropertiesLoader.loadProperties(CONFIG_FILE);

    public static String get(String key) {
        return properties.getProperty(key);
    }

    public static String getAppName() {
        return get("app.name");
    }

    public static String getAppVersion() {
        return get("app.version");
    }
}
