package com.issuetracker.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesLoader {

    public static Properties loadProperties(String fileName) {
        Properties props = new Properties();
        try (InputStream in = PropertiesLoader.class.getClassLoader().getResourceAsStream(fileName)) {
            if (in == null) {
                throw new IllegalArgumentException("Properties file not found: " + fileName);
            }
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Error loading properties: " + fileName, e);
        }
        return props;
    }
}
