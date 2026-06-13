package com.dsvisualizer.decorator;

import javafx.scene.layout.StackPane;

// [DECORATOR - Base Decorator] Membungkus VisualNode dan mendelegasikan semua method.
// Concrete decorator (HighlightedNode) cukup override method yang ingin diubah.
public abstract class NodeDecorator implements VisualNode {

    // Referensi ke node yang dibungkus
    protected final VisualNode wrappedNode;

    public NodeDecorator(VisualNode wrappedNode) {
        this.wrappedNode = wrappedNode;
    }

    // Delegasi default — di-override oleh HighlightedNode untuk ubah tampilan
    @Override
    public StackPane render() {
        return wrappedNode.render();
    }

    @Override
    public int getValue() {
        return wrappedNode.getValue();
    }

    @Override
    public String getLabel() {
        return wrappedNode.getLabel();
    }
}
