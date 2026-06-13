package com.dsvisualizer.model;

// [POLYMORPHISM - FIFO] Implementasi Queue (First In, First Out).
// insert() menambah di akhir list, remove() menghapus dari awal list (index 0).
// Analogi: antrian loket — orang pertama mengantri = pertama dilayani.
public class QueueStructure extends AbstractStructure {

    public QueueStructure() {
        super();
    }

    public QueueStructure(int maxCapacity) {
        super(maxCapacity);
    }

    // [ENQUEUE] Tambah elemen di akhir list (belakang antrian)
    @Override
    public void insert(int value) {
        if (isFull()) {
            throw new IllegalStateException("[QUEUE ERROR]: Queue sudah penuh! Kapasitas maksimum: " + maxCapacity);
        }
        elements.add(value);
    }

    // [DEQUEUE] Hapus elemen dari awal list (depan antrian) — FIFO
    // Perbedaan kunci: Stack hapus dari akhir, Queue hapus dari awal.
    @Override
    public int remove() {
        if (isEmpty()) {
            throw new IllegalStateException("[QUEUE ERROR]: Queue kosong! Tidak ada elemen untuk di-dequeue.");
        }
        return elements.remove(0);
    }

    // [PEEK] Intip elemen terdepan tanpa menghapus
    @Override
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("[QUEUE ERROR]: Queue kosong! Tidak ada elemen untuk di-peek.");
        }
        return elements.get(0);
    }
}
