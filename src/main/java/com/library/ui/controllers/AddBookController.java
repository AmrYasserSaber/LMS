package com.library.ui.controllers;

import com.library.factory.BookCreateRequest;
import com.library.models.BookType;
import com.library.singleton.LibraryService;
import com.library.ui.UiRouter;
import com.library.utils.ValidationUtils;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class AddBookController {
    private final LibraryService libraryService = LibraryService.getInstance();

    @FXML private ComboBox<BookType> typeCombo;
    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField isbnField;
    @FXML private Spinner<Integer> copiesSpinner;
    @FXML private TextArea contentArea;
    @FXML private Label statusLabel;

    @FXML
    void initialize() {
        typeCombo.setItems(FXCollections.observableArrayList(BookType.values()));
        typeCombo.getSelectionModel().select(BookType.PHYSICAL);
        copiesSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 999, 1));

        typeCombo.valueProperty().addListener((obs, oldVal, newVal) -> syncFormForType(newVal));
        syncFormForType(typeCombo.getValue());
    }

    @FXML
    void backToBooks() {
        UiRouter.go("/com/library/ui/views/books_view.fxml");
    }

    @FXML
    void clearForm() {
        statusLabel.setText("");
        titleField.clear();
        authorField.clear();
        isbnField.clear();
        copiesSpinner.getValueFactory().setValue(1);
        contentArea.clear();
        typeCombo.getSelectionModel().select(BookType.PHYSICAL);
    }

    @FXML
    void addBook() {
        statusLabel.setText("");

        BookType type = typeCombo.getValue();
        String title = titleField.getText();
        String author = authorField.getText();
        String isbn = isbnField.getText();
        Integer copies = copiesSpinner.getValue();
        String content = contentArea.getText();

        if (ValidationUtils.isBlank(title) || ValidationUtils.isBlank(author) || ValidationUtils.isBlank(isbn)) {
            statusLabel.setText("Title, Author, and ISBN are required.");
            return;
        }
        if (!ValidationUtils.isValidIsbn(isbn)) {
            statusLabel.setText("ISBN looks invalid (use 10 or 13 digits).");
            return;
        }

        try {
            libraryService.addBook(new BookCreateRequest(type, title.trim(), author.trim(), isbn.trim(), copies, content));
            statusLabel.setText("Book added.");
            clearForm();
        } catch (Exception e) {
            statusLabel.setText(e.getMessage());
        }
    }

    private void syncFormForType(BookType type) {
        boolean isEbook = type == BookType.EBOOK;

        contentArea.setDisable(!isEbook);
        contentArea.setOpacity(isEbook ? 1.0 : 0.55);

        copiesSpinner.setDisable(isEbook);
        copiesSpinner.setOpacity(isEbook ? 0.55 : 1.0);
    }
}

