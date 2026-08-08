package com.food.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBConnection {

    private static final Logger LOGGER =
            Logger.getLogger(DBConnection.class.getName());

    private static final String URL_ENV = "DB_URL";
    private static final String USERNAME_ENV = "DB_USERNAME";
    private static final String PASSWORD_ENV = "DB_PASSWORD";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                    getRequiredEnv(URL_ENV),
                    getRequiredEnv(USERNAME_ENV),
                    getRequiredEnv(PASSWORD_ENV));
        } catch (IllegalStateException e) {
            LOGGER.log(Level.WARNING, e.getMessage());
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE,
                    "MySQL JDBC driver is unavailable in the application classpath.",
                    e);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE,
                    "Unable to connect to the configured InstantFood database.",
                    e);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE,
                    "Unexpected database configuration error.",
                    e);
        }
        return null;
    }

    private static String getRequiredEnv(String key) {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing required environment variable: " + key);
        }
        return value;
    }
}
