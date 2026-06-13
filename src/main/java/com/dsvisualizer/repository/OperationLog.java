package com.dsvisualizer.repository;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

// [ORM ENTITY] Merepresentasikan satu baris data dalam tabel 'operation_log'.
// Setiap aksi (Push/Pop/Enqueue/Dequeue) yang berhasil disimpan sebagai satu entri log.
// Kolom: id (auto), timestamp, structureType, action, value.
@DatabaseTable(tableName = "operation_log")
public class OperationLog {

    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField(canBeNull = false)
    private String timestamp; // Format: yyyy-MM-dd HH:mm:ss

    @DatabaseField(canBeNull = false)
    private String structureType; // "Stack" atau "Queue"

    @DatabaseField(canBeNull = false)
    private String action; // "Push", "Pop", "Enqueue", "Dequeue"

    @DatabaseField(canBeNull = false)
    private int value;

    // Konstruktor tanpa argumen — WAJIB ada untuk ORMLite (refleksi)
    public OperationLog() {
    }

    public OperationLog(String timestamp, String structureType, String action, int value) {
        this.timestamp = timestamp;
        this.structureType = structureType;
        this.action = action;
        this.value = value;
    }

    // Getter & Setter — dibutuhkan oleh ORMLite dan JavaFX TableView
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public String getStructureType() { return structureType; }
    public void setStructureType(String structureType) { this.structureType = structureType; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public int getValue() { return value; }
    public void setValue(int value) { this.value = value; }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + structureType + " - " + action + ": " + value;
    }
}
