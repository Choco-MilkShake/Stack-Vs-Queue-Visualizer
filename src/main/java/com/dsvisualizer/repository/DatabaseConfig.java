package com.dsvisualizer.repository;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;

import java.sql.SQLException;

// [ORM CONFIGURATION] Mengelola koneksi SQLite dan inisialisasi tabel otomatis.
// File dsvisualizer.db dibuat otomatis di root proyek saat pertama kali dijalankan.
// Tabel dibuat tanpa SQL manual (Zero SQL Config) via anotasi ORMLite di OperationLog.
public class DatabaseConfig {

    private static final String DATABASE_URL = "jdbc:sqlite:dsvisualizer.db";
    private ConnectionSource connectionSource;
    private Dao<OperationLog, Integer> operationLogDao;

    public DatabaseConfig() {
        try {
            // Buka koneksi JDBC ke SQLite
            connectionSource = new JdbcConnectionSource(DATABASE_URL);

            // Buat tabel otomatis berdasarkan anotasi di OperationLog
            TableUtils.createTableIfNotExists(connectionSource, OperationLog.class);

            // Buat DAO untuk operasi CRUD
            operationLogDao = DaoManager.createDao(connectionSource, OperationLog.class);

        } catch (SQLException e) {
            System.err.println("[DATABASE ERROR]: Gagal inisialisasi database SQLite.");
            e.printStackTrace();
        }
    }

    public Dao<OperationLog, Integer> getOperationLogDao() {
        return operationLogDao;
    }

    // Wajib dipanggil saat aplikasi ditutup untuk menghindari resource leak
    public void close() {
        if (connectionSource != null) {
            try {
                connectionSource.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
