package com.dsvisualizer.command;

// [COMMAND PATTERN - Interface] Mengkapsulasi operasi sebagai objek.
// Memungkinkan penyimpanan history dan fitur UNDO.
// UI cukup memanggil execute()/undo() tanpa tahu detail implementasi.
public interface Command {

    // Jalankan perintah (insert atau remove)
    void execute();

    // Batalkan perintah yang sudah dijalankan (UNDO)
    void undo();

    // Deskripsi aksi untuk log (contoh: "Push 42")
    String getDescription();
}
