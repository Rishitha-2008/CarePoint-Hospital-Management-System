package hms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Db {
    private Db() {}
    public static Connection connect() throws SQLException {
        String url = System.getenv().getOrDefault("HMS_DB_URL", "jdbc:mysql://localhost:3306/hospital_db?serverTimezone=UTC");
        String user = System.getenv().getOrDefault("HMS_DB_USER", "root");
        String password = System.getenv().getOrDefault("HMS_DB_PASSWORD", "");
        return DriverManager.getConnection(url, user, password);
    }
}
