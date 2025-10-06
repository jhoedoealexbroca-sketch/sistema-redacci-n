package com.ventas.app.repository;

import com.ventas.app.config.DatabaseConfig;

import javax.sql.DataSource;

public abstract class BaseRepository {

    private final DataSource dataSource;

    protected BaseRepository() {
        this.dataSource = DatabaseConfig.getDataSource();
    }

    protected DataSource getDataSource() {
        return dataSource;
    }
}
