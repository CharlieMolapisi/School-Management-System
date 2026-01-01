package com.example.awdassignment5.model.DAO;

import com.example.awdassignment5.util.DBConnectionPool;

import javax.sql.DataSource;

public abstract class BaseDAO {
    private final DataSource dataSource;

    protected BaseDAO() {
        this.dataSource = DBConnectionPool.getDataSource();
    }

    protected DataSource getDataSource() {
        return dataSource;
    }
}
