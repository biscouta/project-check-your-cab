package com.autosuivie.utils;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static boolean initialized;

    private static synchronized Connection localConnection() throws SQLException, IOException {
        Connection db = DriverManager.getConnection(
                "jdbc:h2:./autosuivi-local;MODE=MySQL;DB_CLOSE_DELAY=-1", "sa", "");
        if (!initialized) {
            try (InputStream sql = DBConnection.class.getResourceAsStream("/autosuivi.sql");
                 var statement = db.createStatement()) {
                if (sql == null) throw new SQLException("Schéma autosuivi.sql introuvable.");
                String script = new String(sql.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
                for (String query : script.split(";")) {
                    if (query.strip().startsWith("CREATE TABLE")) statement.execute(query);
                }
                initialized = true;
            } catch (IOException | SQLException error) {
                db.close();
                throw error;
            }
        }
        return db;
    }

    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();

        try (InputStream input = DBConnection.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (input == null) {
                return localConnection();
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

