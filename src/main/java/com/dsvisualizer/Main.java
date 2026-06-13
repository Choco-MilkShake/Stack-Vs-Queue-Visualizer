package com.dsvisualizer;

import com.dsvisualizer.repository.DatabaseConfig;
import com.dsvisualizer.repository.LogRepository;
import com.dsvisualizer.ui.MainView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

// [ENTRY POINT] Kelas utama yang menjalankan aplikasi DS Visualizer.
// Menginisialisasi DatabaseConfig, LogRepository, dan MainView.
// Tidak menggunakan module-info.java — jalankan via: mvn javafx:run
public class Main extends Application {

    private DatabaseConfig databaseConfig;

    @Override
    public void start(Stage primaryStage) {
        // Inisialisasi database dan repository
        databaseConfig = new DatabaseConfig();
        LogRepository logRepository = new LogRepository(databaseConfig.getOperationLogDao());

        // Buat layout UI utama (dependency injection via konstruktor)
        MainView mainView = new MainView(logRepository);

        // Set scene dan tampilkan
        Scene scene = new Scene(mainView, 920, 680);
        primaryStage.setTitle("DS Visualizer — Stack vs Queue");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);
        primaryStage.show();

        System.out.println("[DS VISUALIZER]: Aplikasi berhasil dijalankan!");
    }

    // Tutup koneksi database saat aplikasi ditutup
    @Override
    public void stop() {
        if (databaseConfig != null) {
            databaseConfig.close();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
