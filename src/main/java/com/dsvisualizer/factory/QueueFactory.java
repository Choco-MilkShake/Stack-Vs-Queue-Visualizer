package com.dsvisualizer.factory;

import com.dsvisualizer.model.DataStructure;
import com.dsvisualizer.model.QueueStructure;

// [FACTORY METHOD - Concrete] Pabrik khusus untuk membuat QueueStructure.
// Dipanggil saat pengguna menekan tombol "Buat Queue" di UI.
public class QueueFactory implements StructureFactory {

    @Override
    public DataStructure create() {
        return new QueueStructure();
    }
}
