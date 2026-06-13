package com.dsvisualizer.factory;

import com.dsvisualizer.model.DataStructure;

// [FACTORY METHOD - Interface] Kontrak pabrik pembuatan struktur data.
// UI tidak memanggil new StackStructure()/QueueStructure() langsung,
// melainkan meminta Factory untuk menginstansiasi objeknya.
public interface StructureFactory {

    // Membuat dan mengembalikan instance DataStructure baru
    DataStructure create();
}
