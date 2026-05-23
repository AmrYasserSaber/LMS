package com.library;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;

public class LibraryApp extends Application {
    private static Scene scene;

    @Override
    public void start(Stage stage) throws Exception {
        scene = new Scene(loadFxml("/com/library/ui/views/app.fxml"), 1200, 800);
        scene.getStylesheets().add(LibraryApp.class.getResource("/com/library/ui/styles/app.css").toExternalForm());

        stage.setTitle("Library Management System");
        stage.setMinWidth(1100);
        stage.setMinHeight(720);
        stage.setScene(scene);
        stage.show();
    }

    public static void setRoot(String viewFxmlPath) {
        try {
            scene.setRoot(loadFxml(viewFxmlPath));
        } catch (Exception e) {
            throw new RuntimeException("Failed to load view: " + viewFxmlPath, e);
        }
    }

    public static Parent loadFxml(String viewFxmlPath) throws Exception {
        FXMLLoader loader = new FXMLLoader(LibraryApp.class.getResource(viewFxmlPath));
        return loader.load();
    }
}
