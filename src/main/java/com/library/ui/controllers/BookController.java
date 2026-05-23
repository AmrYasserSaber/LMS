package com.library.ui.controllers;

import com.library.factory.BookCreateRequest;
import com.library.models.Book;
import com.library.models.BookType;
import com.library.singleton.LibraryService;
import com.library.ui.UiRouter;
import com.library.utils.ValidationUtils;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.Locale;

public class BookController {
    private final LibraryService libraryService = LibraryService.getInstance();

    @FXML private TableView<Book> booksTable;
    @FXML private TextField searchField;

    private final ObservableList<Book> books = FXCollections.observableArrayList();
    private final ObservableList<Book> filteredBooks = FXCollections.observableArrayList();

    @FXML
    void initialize() {
        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));
        titleCol.setPrefWidth(220);

        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getAuthor()));
        authorCol.setPrefWidth(160);

        TableColumn<Book, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getType().name()));
        typeCol.setPrefWidth(90);

        TableColumn<Book, String> isbnCol = new TableColumn<>("ISBN");
        isbnCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getIsbn()));
        isbnCol.setPrefWidth(140);

        TableColumn<Book, String> availabilityCol = new TableColumn<>("Available");
        availabilityCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(
                c.getValue().getAvailableCopies() + "/" + c.getValue().getTotalCopies()
        ));
        availabilityCol.setPrefWidth(110);

        booksTable.getColumns().setAll(titleCol, authorCol, typeCol, isbnCol, availabilityCol);
        booksTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        booksTable.setItems(filteredBooks);

        searchField.textProperty().addListener((obs, oldVal, newVal) -> applyFilter(newVal));

        refresh();
    }

    @FXML
    void refreshAction() {
        refresh();
    }

    @FXML
    void openAddBook() {
        UiRouter.go("/com/library/ui/views/add_book.fxml");
    }

    private void refresh() {
        books.setAll(libraryService.listBooks());
        applyFilter(searchField.getText());
    }

    private void applyFilter(String query) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        if (q.isEmpty()) {
            filteredBooks.setAll(books);
            return;
        }
        filteredBooks.setAll(books.filtered(b ->
                b.getTitle().toLowerCase(Locale.ROOT).contains(q)
                        || b.getAuthor().toLowerCase(Locale.ROOT).contains(q)
                        || b.getIsbn().toLowerCase(Locale.ROOT).contains(q)
        ));
    }

    // no form on this page; add/edit belongs to dedicated screens.
}
