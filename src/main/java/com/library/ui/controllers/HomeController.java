package com.library.ui.controllers;

import com.library.LibraryApp;
import javafx.fxml.FXML;

public class HomeController {
    @FXML
    void openBooks() {
        LibraryApp.setRoot("/com/library/ui/views/app.fxml");
    }

    @FXML
    void openBorrow() {
        LibraryApp.setRoot("/com/library/ui/views/app.fxml");
    }

    @FXML
    void openUsers() {
        LibraryApp.setRoot("/com/library/ui/views/app.fxml");
    }
}
