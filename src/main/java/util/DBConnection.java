package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Error loading the database driver.", e);
        }
        return DriverManager.getConnection(
                env("DB_URL", "jdbc:postgresql://ep-sweet-credit-awyptl5r-pooler.c-12.us-east-1.aws.neon.tech/neondb?sslmode=require&channel_binding=require"),
                env("DB_USER", "neondb_owner"),
                env("DB_PASSWORD", "npg_wp3yKb6jIMri"));
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value != null ? value : defaultValue;
    }
}