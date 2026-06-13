package com.dsvisualizer.model;

import java.util.List;

// [INTERFACE] Kontrak dasar semua struktur data dalam project ini.
// Memungkinkan StackStructure dan QueueStructure diperlakukan seragam (Polymorphism).
public interface DataStructure {

    void insert(int value);
    int remove();
    List<Integer> getElements();
    int peek();
    boolean isEmpty();
    boolean isFull();
    int getMaxCapacity();
}
