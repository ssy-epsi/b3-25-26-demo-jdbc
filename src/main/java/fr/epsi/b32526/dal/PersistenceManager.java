package fr.epsi.b32526.dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;

public final class PersistenceManager {
    private static final String DB_URL;
    private static final String DB_USER;
    private static final String DB_PASSWORD;
    private static Connection connexion;

    static {
        ResourceBundle bundle = ResourceBundle.getBundle("app");
        DB_URL = bundle.getString("db.url");
        DB_USER = bundle.getString("db.user");
        DB_PASSWORD = bundle.getString("db.pwd");
    }

    private PersistenceManager() {
    }

    public static Connection getConnexion() throws SQLException {
        if (null == connexion || !connexion.isValid(2)) {
            connexion = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        }
        return connexion;
    }

    public static void closeConnection() throws SQLException {
        if (null != connexion || connexion.isValid(2)) {
            connexion.close();
        }
    }
}
