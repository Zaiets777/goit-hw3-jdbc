package org.example;

import org.flywaydb.core.Flyway;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final Database INSTANCE = new Database();
    private Connection connection;

    private Database() {
        try {
            String dbUrl = "jdbc:h2:./testdb";
            String user = "sa";
            String password = "";

            // 1. Створюємо підключення
            connection = DriverManager.getConnection(dbUrl, user, password);

            // 2. Запускаємо міграції Flyway
            Flyway flyway = Flyway.configure()
                    .dataSource(dbUrl, user, password)
                    .load();
            flyway.migrate();

        } catch (SQLException e) {
            throw new RuntimeException("Помилка підключення до бази даних", e);
        }
    }

    public static Database getInstance() {
        return INSTANCE;
    }

    public Connection getConnection() {
        return connection;
    }
}