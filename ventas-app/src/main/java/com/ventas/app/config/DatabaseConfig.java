package com.ventas.app.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

/**
 * Configuración centralizada del pool de conexiones a MySQL.
 */
public final class DatabaseConfig {

    private static HikariDataSource dataSource;

    private DatabaseConfig() {
    }

    public static void initialize() {
        if (dataSource != null) {
            return;
        }
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(System.getProperty("ventas.db.url", "jdbc:mysql://localhost:3306/ventas_modernas"));
        config.setUsername(System.getProperty("ventas.db.user", "ventas"));
        config.setPassword(System.getProperty("ventas.db.password", "ventas123"));
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setPoolName("VentasPool");
        dataSource = new HikariDataSource(config);
    }

    public static DataSource getDataSource() {
        if (dataSource == null) {
            initialize();
        }
        return dataSource;
    }

    public static void close() {
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
