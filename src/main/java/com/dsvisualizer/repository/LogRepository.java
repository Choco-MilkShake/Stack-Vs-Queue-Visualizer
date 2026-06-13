package com.dsvisualizer.repository;

import com.j256.ormlite.dao.Dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// [REPOSITORY PATTERN] Menangani operasi CRUD untuk OperationLog di database.
// Memisahkan logika akses data dari UI dan model.
public class LogRepository {

    private final Dao<OperationLog, Integer> dao;

    public LogRepository(Dao<OperationLog, Integer> dao) {
        this.dao = dao;
    }

    // Simpan satu entri log ke database
    public void saveLog(OperationLog log) {
        try {
            dao.create(log);
        } catch (SQLException e) {
            System.err.println("[DATABASE ERROR]: Gagal menyimpan log operasi.");
            e.printStackTrace();
        }
    }

    // Ambil semua log dari database, urut berdasarkan ID descending (terbaru di atas)
    public List<OperationLog> getAllLogs() {
        try {
            return dao.queryBuilder()
                    .orderBy("id", false)
                    .query();
        } catch (SQLException e) {
            System.err.println("[DATABASE ERROR]: Gagal mengambil log operasi.");
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
