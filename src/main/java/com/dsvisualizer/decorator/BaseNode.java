package com.dsvisualizer.decorator;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

// [DECORATOR - Concrete Component] Node dasar berupa kotak abu-abu dengan angka.
// Digunakan untuk elemen biasa. Bisa dibungkus HighlightedNode untuk elemen Top/Front.
public class BaseNode implements VisualNode {

    private final int value;

    public BaseNode(int value) {
        this.value = value;
    }

    // Render kotak abu-abu (Rectangle 80x50) dengan Label angka di tengah
    @Override
    public StackPane render() {
        Rectangle rect = new Rectangle(80, 50);
        rect.setFill(Color.web("#B0BEC5"));
        rect.setStroke(Color.web("#78909C"));
        rect.setStrokeWidth(2);
        rect.setArcWidth(10);
        rect.setArcHeight(10);

        Label label = new Label(String.valueOf(value));
        label.setFont(Font.font("System", FontWeight.BOLD, 16));
        label.setTextFill(Color.web("#263238"));

        StackPane pane = new StackPane(rect, label);
        pane.setAlignment(Pos.CENTER);
        pane.setPrefSize(80, 50);

        return pane;
    }

    @Override
    public int getValue() {
        return value;
    }

    @Override
    public String getLabel() {
        return String.valueOf(value);
    }
}
