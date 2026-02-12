package com.issuetracker.util;

import com.issuetracker.exception.DatabaseException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnectionUtil {

    private static final String DB_PROPS = "db.properties";

    public static Connection getConnection() {
        try {
            Properties props = PropertiesLoader.loadProperties(DB_PROPS);

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.username");
            String pass = props.getProperty("db.password");
            String driver = props.getProperty("db.driver");

            Class.forName(driver);
            return DriverManager.getConnection(url, user, pass);
        } catch (SQLException | ClassNotFoundException e) {
            throw new DatabaseException("Error establishing DB connection", e);
        }
    }
}
