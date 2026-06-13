package com.dsvisualizer.model;

// [POLYMORPHISM - LIFO] Implementasi Stack (Last In, First Out).
// insert() menambah di akhir list, remove() menghapus dari akhir list.
// Analogi: tumpukan piring — piring terakhir diletakkan = pertama diambil.
public class StackStructure extends AbstractStructure {

    public StackStructure() {
        super();
    }

    public StackStructure(int maxCapacity) {
        super(maxCapacity);
    }

    // [PUSH] Tambah elemen di akhir list (atas tumpukan)
    @Override
    public void insert(int value) {
        if (isFull()) {
            throw new IllegalStateException("[STACK ERROR]: Stack sudah penuh! Kapasitas maksimum: " + maxCapacity);
        }
        elements.add(value);
    }

    // [POP] Hapus elemen dari akhir list (atas tumpukan) — LIFO
    @Override
    public int remove() {
        if (isEmpty()) {
            throw new IllegalStateException("[STACK ERROR]: Stack kosong! Tidak ada elemen untuk di-pop.");
        }
        return elements.remove(elements.size() - 1);
    }

    // [PEEK] Intip elemen teratas tanpa menghapus
    @Override
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("[STACK ERROR]: Stack kosong! Tidak ada elemen untuk di-peek.");
        }
        return elements.get(elements.size() - 1);
    }
}
