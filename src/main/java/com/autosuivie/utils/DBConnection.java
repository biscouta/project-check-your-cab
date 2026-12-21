package com.autosuivie.utils;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();

        try (InputStream input = DBConnection.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new SQLException("Le fichier db.properties est introuvable.");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new SQLException("Impossible de lire db.properties.", e);
        }

        String url = properties.getProperty("db.url");
        String user = properties.getProperty("db.user");
        String password = properties.getProperty("db.password");

        if (url == null || user == null || password == null) {
            throw new SQLException("Vérifiez db.url, db.user et db.password dans db.properties.");
        }

        return DriverManager.getConnection(url, user, password);
    }
}
