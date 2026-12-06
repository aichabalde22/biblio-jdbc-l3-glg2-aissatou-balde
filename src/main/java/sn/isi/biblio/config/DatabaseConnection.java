package sn.isi.biblio.config;

import sn.isi.biblio.exception.DaoException;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {

    private static final String PROPERTIES_FILE = "/db.properties";
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = DatabaseConnection.class.getResourceAsStream(PROPERTIES_FILE)) {
            if (input == null) {
                throw new DaoException("Fichier de configuration introuvable : " + PROPERTIES_FILE);
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new DaoException("Erreur lors du chargement de " + PROPERTIES_FILE, e);
        }
    }

    private DatabaseConnection() {
        // Classe utilitaire
    }

    public static Connection getConnection() {
        String url = PROPERTIES.getProperty("db.url");
        String user = PROPERTIES.getProperty("db.user");
        String password = PROPERTIES.getProperty("db.password");

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new DaoException("Impossible d'établir la connexion à la base de données", e);
        }
    }
}