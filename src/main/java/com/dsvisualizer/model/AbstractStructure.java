package com.dsvisualizer.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// [ABSTRACT CLASS + INHERITANCE] Basis/fondasi semua struktur data.
// Menyediakan implementasi method yang sama (isEmpty, isFull, getElements),
// sementara insert(), remove(), peek() dibiarkan abstract untuk di-override subclass.
public abstract class AbstractStructure implements DataStructure {

    // List penyimpan elemen, protected agar bisa diakses subclass
    protected List<Integer> elements;

    // Batas maksimum elemen (default: 10)
    protected int maxCapacity;

    public AbstractStructure() {
        this.elements = new ArrayList<>();
        this.maxCapacity = 10;
    }

    public AbstractStructure(int maxCapacity) {
        this.elements = new ArrayList<>();
        this.maxCapacity = maxCapacity;
    }

    // Mengembalikan salinan list (defensive copy) agar tidak bisa dimodifikasi dari luar
    @Override
    public List<Integer> getElements() {
        return Collections.unmodifiableList(new ArrayList<>(elements));
    }

    @Override
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    @Override
    public boolean isFull() {
        return elements.size() >= maxCapacity;
    }

    @Override
    public int getMaxCapacity() {
        return maxCapacity;
    }

    // Abstract — wajib di-override oleh StackStructure dan QueueStructure
    @Override
    public abstract void insert(int value);

    @Override
    public abstract int remove();

    @Override
    public abstract int peek();
}
