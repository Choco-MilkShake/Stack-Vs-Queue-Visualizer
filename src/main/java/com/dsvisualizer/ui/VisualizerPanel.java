package com.dsvisualizer.ui;

import com.dsvisualizer.decorator.BaseNode;
import com.dsvisualizer.decorator.HighlightedNode;
import com.dsvisualizer.decorator.VisualNode;
import com.dsvisualizer.model.DataStructure;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

// [UI COMPONENT] Panel visualisasi yang merender elemen struktur data sebagai kotak.
// Stack: VBox vertikal (bawah ke atas), Queue: HBox horizontal (kiri ke kanan).
// Menggunakan Decorator Pattern — BaseNode untuk elemen biasa, HighlightedNode untuk Top/Front.
public class VisualizerPanel extends StackPane {

    private VBox stackContainer;
    private HBox queueContainer;
    private Label emptyLabel;
    private Label titleLabel;

    public VisualizerPanel() {
        setPrefSize(860, 350);
        setMinHeight(300);
        setPadding(new Insets(20));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #ECEFF1; -fx-background-radius: 12;");

        emptyLabel = new Label("Pilih jenis struktur data dan klik \"Buat Baru\" untuk memulai");
        emptyLabel.setFont(Font.font("System", FontWeight.NORMAL, 14));
        emptyLabel.setTextFill(Color.web("#78909C"));

        getChildren().add(emptyLabel);
    }

    // Bersihkan dan render ulang seluruh elemen berdasarkan isi DataStructure
    public void refresh(DataStructure structure, String type) {
        getChildren().clear();

        if (structure == null) {
            getChildren().add(emptyLabel);
            return;
        }

        List<Integer> elements = structure.getElements();

        if (elements.isEmpty()) {
            Label kosongLabel = new Label(type + " kosong. Silakan insert elemen.");
            kosongLabel.setFont(Font.font("System", FontWeight.NORMAL, 14));
            kosongLabel.setTextFill(Color.web("#78909C"));
            getChildren().add(kosongLabel);
            return;
        }

        if (type.equals("Stack")) {
            renderStack(elements);
        } else {
            renderQueue(elements);
        }
    }

    // Render Stack: vertikal dari atas ke bawah, elemen teratas (index terakhir) di atas
    private void renderStack(List<Integer> elements) {
        stackContainer = new VBox(8);
        stackContainer.setAlignment(Pos.BOTTOM_CENTER);
        stackContainer.setPadding(new Insets(10));

        titleLabel = new Label("📚 STACK (LIFO) — Top ↑");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.web("#37474F"));

        VBox wrapper = new VBox(10);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.getChildren().add(titleLabel);

        for (int i = elements.size() - 1; i >= 0; i--) {
            int value = elements.get(i);
            VisualNode node;

            // [DECORATOR] Elemen teratas → HighlightedNode, sisanya → BaseNode
            if (i == elements.size() - 1) {
                node = new HighlightedNode(new BaseNode(value), "TOP");
            } else {
                node = new BaseNode(value);
            }

            stackContainer.getChildren().add(node.render());
        }

        wrapper.getChildren().add(stackContainer);
        getChildren().add(wrapper);
    }

    // Render Queue: horizontal dari kiri ke kanan, elemen terdepan (index 0) di kiri
    private void renderQueue(List<Integer> elements) {
        queueContainer = new HBox(8);
        queueContainer.setAlignment(Pos.CENTER_LEFT);
        queueContainer.setPadding(new Insets(10));

        titleLabel = new Label("📋 QUEUE (FIFO) — Front ← → Rear");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.web("#37474F"));

        VBox wrapper = new VBox(10);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.getChildren().add(titleLabel);

        for (int i = 0; i < elements.size(); i++) {
            int value = elements.get(i);
            VisualNode node;

            // [DECORATOR] Elemen terdepan → HighlightedNode, sisanya → BaseNode
            if (i == 0) {
                node = new HighlightedNode(new BaseNode(value), "FRONT");
            } else {
                node = new BaseNode(value);
            }

            queueContainer.getChildren().add(node.render());
        }

        wrapper.getChildren().add(queueContainer);
        getChildren().add(wrapper);
    }
}
