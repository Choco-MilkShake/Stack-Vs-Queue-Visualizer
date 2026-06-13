package com.dsvisualizer.command;

import java.util.Stack;

// [COMMAND PATTERN - Invoker] Mengelola eksekusi dan history command.
// Menyimpan command yang sudah dieksekusi ke Stack (LIFO) untuk fitur UNDO.
// UI memanggil executeCommand() untuk aksi dan undoLastCommand() untuk membatalkan.
public class CommandInvoker {

    // Stack history — LIFO karena undo membatalkan aksi TERAKHIR
    private final Stack<Command> history;

    public CommandInvoker() {
        this.history = new Stack<>();
    }

    // Jalankan command dan simpan ke history
    public void executeCommand(Command command) {
        command.execute();
        history.push(command);
    }

    // Ambil command terakhir dari history dan panggil undo()
    public String undoLastCommand() {
        if (history.isEmpty()) {
            return null;
        }
        Command lastCommand = history.pop();
        lastCommand.undo();
        return lastCommand.getDescription();
    }

    public boolean canUndo() {
        return !history.isEmpty();
    }

    // Reset history saat membuat struktur data baru
    public void clearHistory() {
        history.clear();
    }
}
