package com.library.ui.controllers;

import com.library.models.BorrowRecord;
import com.library.singleton.LibraryService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {
    private final LibraryService libraryService = LibraryService.getInstance();

    @FXML private Label booksCountLabel;
    @FXML private Label usersCountLabel;
    @FXML private Label activeBorrowsCountLabel;

    @FXML
    void initialize() {
        refresh();
    }

    private void refresh() {
        booksCountLabel.setText(String.valueOf(libraryService.listBooks().size()));
        usersCountLabel.setText(String.valueOf(libraryService.listUsers().size()));
        long active = libraryService.listBorrowRecords().stream().filter(r -> !r.isReturned()).count();
        activeBorrowsCountLabel.setText(String.valueOf(active));
    }
}

