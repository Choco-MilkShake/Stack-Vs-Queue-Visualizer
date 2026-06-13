package com.dsvisualizer.decorator;

import javafx.scene.layout.StackPane;

// [DECORATOR PATTERN - Interface] Kontrak representasi visual setiap node.
// Memungkinkan penambahan dekorasi (warna, label) secara dinamis
// tanpa mengubah kelas BaseNode (Open/Closed Principle).
public interface VisualNode {

    // Merender node sebagai StackPane (Rectangle + Label)
    StackPane render();

    // Nilai integer yang disimpan dalam node
    int getValue();

    // Label teks yang ditampilkan (angka saja, atau angka + "TOP"/"FRONT")
    String getLabel();
}
