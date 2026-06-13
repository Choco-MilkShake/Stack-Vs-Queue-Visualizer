package com.dsvisualizer.command;

import com.dsvisualizer.model.DataStructure;

// [COMMAND PATTERN - Concrete] Mengkapsulasi operasi INSERT (Push/Enqueue).
// execute() memanggil structure.insert(value).
// undo() memanggil structure.remove() untuk membatalkan insert terakhir.
public class InsertCommand implements Command {

    private final DataStructure structure;
    private final int value;
    private final String structureType; // "Stack" atau "Queue"

    public InsertCommand(DataStructure structure, int value, String structureType) {
        this.structure = structure;
        this.value = value;
        this.structureType = structureType;
    }

    @Override
    public void execute() {
        structure.insert(value);
    }

    // Undo insert = remove elemen yang baru dimasukkan
    @Override
    public void undo() {
        structure.remove();
    }

    @Override
    public String getDescription() {
        String action = structureType.equals("Stack") ? "Push" : "Enqueue";
        return action + " " + value;
    }

    // Getter untuk keperluan logging ke database
    public int getValue() {
        return value;
    }

    public String getActionName() {
        return structureType.equals("Stack") ? "Push" : "Enqueue";
    }
}
