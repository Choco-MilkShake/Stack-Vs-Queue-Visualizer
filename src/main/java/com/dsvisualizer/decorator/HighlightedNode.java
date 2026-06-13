package com.dsvisualizer.decorator;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

// [DECORATOR - Concrete Decorator] Membungkus BaseNode untuk memberi warna merah
// dan label posisi ("TOP" untuk Stack, "FRONT" untuk Queue) secara dinamis.
// Digunakan hanya pada elemen di posisi khusus, tanpa mengubah kelas BaseNode.
public class HighlightedNode extends NodeDecorator {

    private final String positionLabel; // "TOP" atau "FRONT"

    public HighlightedNode(VisualNode wrappedNode, String positionLabel) {
        super(wrappedNode);
        this.positionLabel = positionLabel;
    }

    // Override render: kotak merah dengan label angka + posisi
    @Override
    public StackPane render() {
        Rectangle rect = new Rectangle(80, 50);
        rect.setFill(Color.web("#EF5350"));
        rect.setStroke(Color.web("#C62828"));
        rect.setStrokeWidth(2.5);
        rect.setArcWidth(10);
        rect.setArcHeight(10);

        Label label = new Label(wrappedNode.getValue() + "\n" + positionLabel);
        label.setFont(Font.font("System", FontWeight.BOLD, 14));
        label.setTextFill(Color.WHITE);
        label.setAlignment(Pos.CENTER);

        StackPane pane = new StackPane(rect, label);
        pane.setAlignment(Pos.CENTER);
        pane.setPrefSize(80, 50);

        return pane;
    }

    @Override
    public String getLabel() {
        return wrappedNode.getValue() + " [" + positionLabel + "]";
    }
}
