package com.library.ui.controllers;

import com.library.models.User;
import com.library.singleton.LibraryService;
import com.library.utils.ValidationUtils;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class UserController {
    private final LibraryService libraryService = LibraryService.getInstance();

    @FXML private TableView<User> usersTable;
    @FXML private TextField nameField;
    @FXML private CheckBox premiumCheck;
    @FXML private Label statusLabel;

    private final ObservableList<User> users = FXCollections.observableArrayList();

    @FXML
    void initialize() {
        TableColumn<User, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getName()));
        nameCol.setPrefWidth(200);

        TableColumn<User, String> premiumCol = new TableColumn<>("Premium");
        premiumCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().isPremium() ? "Yes" : "No"));
        premiumCol.setPrefWidth(90);

        usersTable.getColumns().setAll(nameCol, premiumCol);
        usersTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        usersTable.setItems(users);

        refresh();
    }

    @FXML
    void refreshAction() {
        refresh();
    }

    @FXML
    void addUser() {
        statusLabel.setText("");
        String name = nameField.getText();
        boolean premium = premiumCheck.isSelected();

        if (ValidationUtils.isBlank(name)) {
            statusLabel.setText("Name is required.");
            return;
        }

        libraryService.addUser(name.trim(), premium);
        nameField.clear();
        premiumCheck.setSelected(false);
        refresh();
        statusLabel.setText("User added.");
    }

    private void refresh() {
        users.setAll(libraryService.listUsers());
    }
}
