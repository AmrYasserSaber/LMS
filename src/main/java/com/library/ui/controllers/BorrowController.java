package com.library.ui.controllers;

import com.library.models.Book;
import com.library.models.BorrowRecord;
import com.library.models.User;
import com.library.singleton.LibraryService;
import com.library.utils.DateUtils;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class BorrowController {
    private final LibraryService libraryService = LibraryService.getInstance();

    @FXML private ComboBox<User> userCombo;
    @FXML private ComboBox<Book> bookCombo;
    @FXML private TableView<BorrowRecord> recordsTable;
    @FXML private TextArea ebookContentArea;
    @FXML private Label statusLabel;

    private final ObservableList<BorrowRecord> records = FXCollections.observableArrayList();

    @FXML
    void initialize() {
        userCombo.setItems(FXCollections.observableArrayList(libraryService.listUsers()));
        bookCombo.setItems(FXCollections.observableArrayList(libraryService.listBooks()));

        TableColumn<BorrowRecord, String> userCol = new TableColumn<>("User");
        userCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(resolveUserName(c.getValue().getUserId())));
        userCol.setPrefWidth(140);

        TableColumn<BorrowRecord, String> bookCol = new TableColumn<>("Book");
        bookCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(resolveBookTitle(c.getValue().getBookId())));
        bookCol.setPrefWidth(220);

        TableColumn<BorrowRecord, String> borrowCol = new TableColumn<>("Borrowed");
        borrowCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(DateUtils.format(c.getValue().getBorrowDate())));
        borrowCol.setPrefWidth(95);

        TableColumn<BorrowRecord, String> dueCol = new TableColumn<>("Due");
        dueCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(DateUtils.format(c.getValue().getDueDate())));
        dueCol.setPrefWidth(95);

        TableColumn<BorrowRecord, String> returnedCol = new TableColumn<>("Returned");
        returnedCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(
                c.getValue().isReturned() ? DateUtils.format(c.getValue().getReturnDate()) : ""
        ));
        returnedCol.setPrefWidth(95);

        recordsTable.getColumns().setAll(userCol, bookCol, borrowCol, dueCol, returnedCol);
        recordsTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        recordsTable.setItems(records);

        refresh();
    }

    @FXML
    void refreshAction() {
        refresh();
    }

    @FXML
    void borrow() {
        statusLabel.setText("");
        ebookContentArea.clear();

        User user = userCombo.getValue();
        Book book = bookCombo.getValue();
        if (user == null || book == null) {
            statusLabel.setText("Select a user and a book.");
            return;
        }

        try {
            libraryService.borrow(user.getId(), book.getId());
            refresh();
            statusLabel.setText("Borrowed successfully.");
        } catch (Exception e) {
            statusLabel.setText(e.getMessage());
        }
    }

    @FXML
    void returnSelected() {
        statusLabel.setText("");
        BorrowRecord selected = recordsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Select a borrow record to return.");
            return;
        }
        try {
            libraryService.returnBook(selected.getId());
            refresh();
            statusLabel.setText("Returned successfully.");
        } catch (Exception e) {
            statusLabel.setText(e.getMessage());
        }
    }

    @FXML
    void accessEbook() {
        statusLabel.setText("");
        ebookContentArea.clear();

        User user = userCombo.getValue();
        Book book = bookCombo.getValue();
        if (user == null || book == null) {
            statusLabel.setText("Select a user and a book.");
            return;
        }

        try {
            String content = libraryService.accessEBookContent(user.getId(), book.getId());
            ebookContentArea.setText(content);
            statusLabel.setText("EBook content loaded (proxy allowed).");
        } catch (Exception e) {
            statusLabel.setText(e.getMessage());
        }
    }

    private void refresh() {
        records.setAll(libraryService.listBorrowRecords());
        userCombo.setItems(FXCollections.observableArrayList(libraryService.listUsers()));
        bookCombo.setItems(FXCollections.observableArrayList(libraryService.listBooks()));
    }

    private String resolveUserName(String userId) {
        Map<String, User> users = libraryService.listUsers().stream().collect(Collectors.toMap(User::getId, Function.identity(), (a, b) -> a));
        User user = users.get(userId);
        return user == null ? userId : user.getName();
    }

    private String resolveBookTitle(String bookId) {
        Map<String, Book> books = libraryService.listBooks().stream().collect(Collectors.toMap(Book::getId, Function.identity(), (a, b) -> a));
        Book book = books.get(bookId);
        return book == null ? bookId : book.getTitle();
    }
}
