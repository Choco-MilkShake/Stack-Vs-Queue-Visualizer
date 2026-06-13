package com.dsvisualizer.factory;

import com.dsvisualizer.model.DataStructure;
import com.dsvisualizer.model.StackStructure;

// [FACTORY METHOD - Concrete] Pabrik khusus untuk membuat StackStructure.
// Dipanggil saat pengguna menekan tombol "Buat Stack" di UI.
public class StackFactory implements StructureFactory {

    @Override
    public DataStructure create() {
        return new StackStructure();
    }
}
