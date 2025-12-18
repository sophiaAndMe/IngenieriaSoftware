package ingsoftware.data.config;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public final class DataSourceConfig {

    private DataSourceConfig() {}

    public static DataSource createDataSource() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(getJdbcUrl());
        config.setUsername(getEnvOrDefault("POSTGRES_USER", "postgres"));
        config.setPassword(getEnvOrDefault("POSTGRES_PASSWORD", "root"));
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setIdleTimeout(10_000);
        config.setConnectionTimeout(10_000);
        config.setPoolName("ingsoftware-hikari-pool");
        return new HikariDataSource(config);
    }

    private static String getJdbcUrl() {
        String host = getEnvOrDefault("DB_HOST", "localhost");
        String port = getEnvOrDefault("DB_PORT", "5432");
        String db = getEnvOrDefault("POSTGRES_DB", "restaurante_data");
        return String.format("jdbc:postgresql://%s:%s/%s", host, port, db);
    }

    private static String getEnvOrDefault(String name, String defaultValue) {
        String v = System.getenv(name);
        return (v == null || v.isBlank()) ? defaultValue : v;
    }
}
