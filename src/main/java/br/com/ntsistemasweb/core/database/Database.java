package br.com.ntsistemasweb.core.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.flywaydb.core.Flyway;

public final class Database {
    private Database() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                DatabaseConfig.url(),
                DatabaseConfig.username(),
                DatabaseConfig.password());
    }

    public static void migrate() {
        Flyway.configure()
                .dataSource(DatabaseConfig.url(), DatabaseConfig.username(), DatabaseConfig.password())
                .load()
                .migrate();
    }
}