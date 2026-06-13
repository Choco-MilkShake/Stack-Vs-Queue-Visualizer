package com.dsvisualizer.ui;

import com.dsvisualizer.command.CommandInvoker;
import com.dsvisualizer.command.InsertCommand;
import com.dsvisualizer.command.RemoveCommand;
import com.dsvisualizer.factory.QueueFactory;
import com.dsvisualizer.factory.StackFactory;
import com.dsvisualizer.factory.StructureFactory;
import com.dsvisualizer.model.DataStructure;
import com.dsvisualizer.repository.LogRepository;
import com.dsvisualizer.repository.OperationLog;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

// [UI COMPOSITION] Layout utama aplikasi menggunakan BorderPane.
// Top: Panel kontrol (ComboBox, TextField, Button).
// Center: VisualizerPanel (area visual kotak-kotak).
// Bottom: TableView log operasi dari database.
// Wiring: Tombol → CommandInvoker → Model → Refresh Visual + Save Log.
public class MainView extends BorderPane {

    // Komponen UI
    private ComboBox<String> structureComboBox;
    private TextField inputField;
    private Button btnCreate, btnInsert, btnRemove, btnUndo;
    private VisualizerPanel visualizerPanel;
    private TableView<OperationLog> logTable;
    private Label statusLabel;

    // Logika bisnis
    private CommandInvoker commandInvoker;
    private DataStructure currentStructure;
    private String currentType;
    private LogRepository logRepository;

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public MainView(LogRepository logRepository) {
        this.logRepository = logRepository;
        this.commandInvoker = new CommandInvoker();

        setPadding(new Insets(15));
        setStyle("-fx-background-color: #FAFAFA;");

        setTop(createControlPanel());
        setCenter(createVisualArea());
        setBottom(createLogPanel());

        refreshLogTable();
        updateButtonStates();
    }

    // Panel kontrol atas: pilihan struktur, input angka, tombol aksi
    private VBox createControlPanel() {
        Label titleLabel = new Label("📊 Data Structure Visualizer");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 22));
        titleLabel.setTextFill(Color.web("#263238"));

        Label subtitleLabel = new Label("Visualisasi interaktif Stack (LIFO) vs Queue (FIFO)");
        subtitleLabel.setFont(Font.font("System", FontWeight.NORMAL, 13));
        subtitleLabel.setTextFill(Color.web("#607D8B"));

        Label pilihLabel = new Label("Pilih Struktur:");
        pilihLabel.setFont(Font.font("System", FontWeight.BOLD, 13));
        pilihLabel.setTextFill(Color.web("#37474F"));

        structureComboBox = new ComboBox<>();
        structureComboBox.getItems().addAll("Stack", "Queue");
        structureComboBox.setValue("Stack");
        structureComboBox.setPrefWidth(120);
        structureComboBox.setStyle(
                "-fx-background-color: white; -fx-border-color: #B0BEC5; " +
                "-fx-border-radius: 6; -fx-background-radius: 6;");

        // [FACTORY PATTERN] Tombol ini memicu pembuatan struktur via Factory
        btnCreate = new Button("🏗 Buat Baru");
        btnCreate.setStyle(
                "-fx-background-color: #1565C0; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-font-size: 13; -fx-background-radius: 8; " +
                "-fx-cursor: hand; -fx-padding: 8 16;");
        btnCreate.setOnAction(e -> handleCreate());

        Region spacer1 = new Region();
        HBox.setHgrow(spacer1, Priority.ALWAYS);

        Label inputLabel = new Label("Nilai:");
        inputLabel.setFont(Font.font("System", FontWeight.BOLD, 13));
        inputLabel.setTextFill(Color.web("#37474F"));

        inputField = new TextField();
        inputField.setPromptText("Masukkan angka...");
        inputField.setPrefWidth(140);
        inputField.setStyle(
                "-fx-background-color: white; -fx-border-color: #B0BEC5; " +
                "-fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 8;");

        btnInsert = new Button("➕ Insert");
        btnInsert.setStyle(
                "-fx-background-color: #2E7D32; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-font-size: 13; -fx-background-radius: 8; " +
                "-fx-cursor: hand; -fx-padding: 8 16;");
        btnInsert.setOnAction(e -> handleInsert());

        btnRemove = new Button("➖ Remove");
        btnRemove.setStyle(
                "-fx-background-color: #C62828; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-font-size: 13; -fx-background-radius: 8; " +
                "-fx-cursor: hand; -fx-padding: 8 16;");
        btnRemove.setOnAction(e -> handleRemove());

        btnUndo = new Button("↩ Undo");
        btnUndo.setStyle(
                "-fx-background-color: #F57F17; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-font-size: 13; -fx-background-radius: 8; " +
                "-fx-cursor: hand; -fx-padding: 8 16;");
        btnUndo.setOnAction(e -> handleUndo());

        HBox controlRow = new HBox(10,
                pilihLabel, structureComboBox, btnCreate,
                spacer1,
                inputLabel, inputField, btnInsert, btnRemove, btnUndo);
        controlRow.setAlignment(Pos.CENTER_LEFT);
        controlRow.setPadding(new Insets(10));
        controlRow.setStyle(
                "-fx-background-color: white; -fx-background-radius: 12; " +
                "-fx-border-color: #E0E0E0; -fx-border-radius: 12;");

        statusLabel = new Label("Selamat datang! Silakan buat struktur data baru untuk memulai.");
        statusLabel.setFont(Font.font("System", FontWeight.NORMAL, 12));
        statusLabel.setTextFill(Color.web("#607D8B"));
        statusLabel.setPadding(new Insets(5, 0, 0, 5));

        VBox topPanel = new VBox(8);
        topPanel.getChildren().addAll(titleLabel, subtitleLabel, controlRow, statusLabel);
        topPanel.setPadding(new Insets(0, 0, 10, 0));

        return topPanel;
    }

    // Area visual tengah: VisualizerPanel dalam ScrollPane
    private ScrollPane createVisualArea() {
        visualizerPanel = new VisualizerPanel();

        ScrollPane scrollPane = new ScrollPane(visualizerPanel);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        scrollPane.setPadding(new Insets(5, 0, 5, 0));

        return scrollPane;
    }

    // Tabel log bawah: TableView menampilkan riwayat operasi dari database
    @SuppressWarnings("unchecked")
    private VBox createLogPanel() {
        Label logTitle = new Label("📝 Riwayat Operasi (Database Log)");
        logTitle.setFont(Font.font("System", FontWeight.BOLD, 14));
        logTitle.setTextFill(Color.web("#37474F"));

        logTable = new TableView<>();
        logTable.setPrefHeight(180);
        logTable.setStyle(
                "-fx-background-color: white; -fx-border-color: #E0E0E0; " +
                "-fx-border-radius: 8; -fx-background-radius: 8;");

        TableColumn<OperationLog, String> colTimestamp = new TableColumn<>("Timestamp");
        colTimestamp.setCellValueFactory(new PropertyValueFactory<>("timestamp"));
        colTimestamp.setPrefWidth(180);

        TableColumn<OperationLog, String> colType = new TableColumn<>("Tipe");
        colType.setCellValueFactory(new PropertyValueFactory<>("structureType"));
        colType.setPrefWidth(100);

        TableColumn<OperationLog, String> colAction = new TableColumn<>("Aksi");
        colAction.setCellValueFactory(new PropertyValueFactory<>("action"));
        colAction.setPrefWidth(120);

        TableColumn<OperationLog, Integer> colValue = new TableColumn<>("Nilai");
        colValue.setCellValueFactory(new PropertyValueFactory<>("value"));
        colValue.setPrefWidth(100);

        logTable.getColumns().addAll(colTimestamp, colType, colAction, colValue);
        logTable.setPlaceholder(new Label("Belum ada riwayat operasi."));

        VBox logPanel = new VBox(8, logTitle, logTable);
        logPanel.setPadding(new Insets(10, 0, 0, 0));

        return logPanel;
    }

    // [FACTORY PATTERN] Buat struktur data baru via StackFactory/QueueFactory
    private void handleCreate() {
        String selectedType = structureComboBox.getValue();
        StructureFactory factory;

        if (selectedType.equals("Stack")) {
            factory = new StackFactory();
        } else {
            factory = new QueueFactory();
        }

        currentStructure = factory.create();
        currentType = selectedType;
        commandInvoker.clearHistory();
        visualizerPanel.refresh(currentStructure, currentType);
        setStatus("✅ " + currentType + " baru berhasil dibuat! Kapasitas: " + currentStructure.getMaxCapacity(), "#2E7D32");
        updateButtonStates();
    }

    // [COMMAND PATTERN] Buat InsertCommand, eksekusi via CommandInvoker, simpan log
    private void handleInsert() {
        if (currentStructure == null) {
            setStatus("⚠️ Buat struktur data terlebih dahulu!", "#E65100");
            return;
        }

        String inputText = inputField.getText().trim();
        if (inputText.isEmpty()) {
            setStatus("⚠️ Masukkan angka terlebih dahulu!", "#E65100");
            return;
        }

        int value;
        try {
            value = Integer.parseInt(inputText);
        } catch (NumberFormatException e) {
            setStatus("⚠️ Input harus berupa angka integer!", "#E65100");
            return;
        }

        if (currentStructure.isFull()) {
            setStatus("⚠️ " + currentType + " sudah penuh! Maksimum: " + currentStructure.getMaxCapacity(), "#E65100");
            return;
        }

        InsertCommand cmd = new InsertCommand(currentStructure, value, currentType);
        try {
            commandInvoker.executeCommand(cmd);
            saveOperationLog(currentType, cmd.getActionName(), value);
            visualizerPanel.refresh(currentStructure, currentType);
            inputField.clear();
            setStatus("✅ " + cmd.getActionName() + " " + value + " berhasil!", "#2E7D32");
        } catch (Exception e) {
            setStatus("❌ Gagal: " + e.getMessage(), "#C62828");
        }

        updateButtonStates();
    }

    // [COMMAND PATTERN] Buat RemoveCommand, eksekusi via CommandInvoker, simpan log
    private void handleRemove() {
        if (currentStructure == null) {
            setStatus("⚠️ Buat struktur data terlebih dahulu!", "#E65100");
            return;
        }

        if (currentStructure.isEmpty()) {
            setStatus("⚠️ " + currentType + " kosong! Tidak ada elemen untuk dihapus.", "#E65100");
            return;
        }

        RemoveCommand cmd = new RemoveCommand(currentStructure, currentType);
        try {
            commandInvoker.executeCommand(cmd);
            saveOperationLog(currentType, cmd.getActionName(), cmd.getRemovedValue());
            visualizerPanel.refresh(currentStructure, currentType);
            setStatus("✅ " + cmd.getActionName() + " " + cmd.getRemovedValue() + " berhasil!", "#2E7D32");
        } catch (Exception e) {
            setStatus("❌ Gagal: " + e.getMessage(), "#C62828");
        }

        updateButtonStates();
    }

    // [COMMAND PATTERN - UNDO] Batalkan command terakhir dari history
    private void handleUndo() {
        if (!commandInvoker.canUndo()) {
            setStatus("⚠️ Tidak ada operasi yang bisa di-undo!", "#E65100");
            return;
        }

        String description = commandInvoker.undoLastCommand();
        visualizerPanel.refresh(currentStructure, currentType);
        setStatus("↩ Undo berhasil: " + description, "#F57F17");
        updateButtonStates();
    }

    // Simpan log operasi ke database
    private void saveOperationLog(String structureType, String action, int value) {
        String timestamp = LocalDateTime.now().format(TIME_FORMAT);
        OperationLog log = new OperationLog(timestamp, structureType, action, value);
        logRepository.saveLog(log);
        refreshLogTable();
    }

    // Muat ulang data log dari database ke TableView
    private void refreshLogTable() {
        List<OperationLog> logs = logRepository.getAllLogs();
        ObservableList<OperationLog> data = FXCollections.observableArrayList(logs);
        logTable.setItems(data);
    }

    private void setStatus(String message, String color) {
        statusLabel.setText(message);
        statusLabel.setTextFill(Color.web(color));
    }

    // Atur state enabled/disabled tombol berdasarkan kondisi saat ini
    private void updateButtonStates() {
        boolean hasStructure = currentStructure != null;
        boolean isEmpty = hasStructure && currentStructure.isEmpty();
        boolean isFull = hasStructure && currentStructure.isFull();

        btnInsert.setDisable(!hasStructure || isFull);
        btnRemove.setDisable(!hasStructure || isEmpty);
        btnUndo.setDisable(!commandInvoker.canUndo());

        if (hasStructure) {
            btnInsert.setText(currentType.equals("Stack") ? "➕ Push" : "➕ Enqueue");
            btnRemove.setText(currentType.equals("Stack") ? "➖ Pop" : "➖ Dequeue");
        } else {
            btnInsert.setText("➕ Insert");
            btnRemove.setText("➖ Remove");
        }
    }
}
