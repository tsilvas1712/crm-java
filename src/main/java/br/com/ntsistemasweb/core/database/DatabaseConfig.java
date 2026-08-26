package br.com.ntsistemasweb.core.database;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class DatabaseConfig {
    private static final Properties PROPERTIES = loadProperties();

    private DatabaseConfig() {
    }

    public static String url() {
        return value("DB_URL", "db.url");
    }

    public static String username() {
        return value("DB_USERNAME", "db.username");
    }

    public static String password() {
        String password = value("DB_PASSWORD", "db.password");
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalStateException(
                    "Configure DB_PASSWORD ou db.password antes de iniciar a aplicacao");
        }
        return password;
    }

    private static String value(String environmentName, String propertyName) {
        String environmentValue = System.getenv(environmentName);
        return environmentValue == null || environmentValue.trim().isEmpty()
                ? PROPERTIES.getProperty(propertyName)
                : environmentValue;
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();

        try (InputStream input = DatabaseConfig.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Nao foi possivel carregar application.properties", exception);
        }

        return properties;
    }
}