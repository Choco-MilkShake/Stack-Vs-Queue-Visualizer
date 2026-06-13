package com.dsvisualizer.command;

import com.dsvisualizer.model.DataStructure;

// [COMMAND PATTERN - Concrete] Mengkapsulasi operasi REMOVE (Pop/Dequeue).
// execute() memanggil structure.remove() dan menyimpan nilai yang dihapus.
// undo() memanggil structure.insert(removedValue) untuk mengembalikan elemen.
public class RemoveCommand implements Command {

    private final DataStructure structure;
    private final String structureType; // "Stack" atau "Queue"
    private int removedValue; // Diisi saat execute(), bukan di konstruktor

    public RemoveCommand(DataStructure structure, String structureType) {
        this.structure = structure;
        this.structureType = structureType;
    }

    @Override
    public void execute() {
        removedValue = structure.remove();
    }

    // Undo remove = insert kembali nilai yang dihapus
    @Override
    public void undo() {
        structure.insert(removedValue);
    }

    @Override
    public String getDescription() {
        String action = structureType.equals("Stack") ? "Pop" : "Dequeue";
        return action + " " + removedValue;
    }

    // Getter untuk keperluan logging ke database
    public int getRemovedValue() {
        return removedValue;
    }

    public String getActionName() {
        return structureType.equals("Stack") ? "Pop" : "Dequeue";
    }
}
