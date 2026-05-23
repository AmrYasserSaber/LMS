package com.library.ui.controllers;

import com.library.ui.UiRouter;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;

public class MainLayoutController {
    @FXML private StackPane contentHost;

    @FXML
    void initialize() {
        UiRouter.attachHost(contentHost);
        UiRouter.go("/com/library/ui/views/dashboard.fxml");
    }

    @FXML
    void showDashboard() {
        UiRouter.go("/com/library/ui/views/dashboard.fxml");
    }

    @FXML
    void showBooks() {
        UiRouter.go("/com/library/ui/views/books_view.fxml");
    }

    @FXML
    void showBorrow() {
        UiRouter.go("/com/library/ui/views/borrow_view.fxml");
    }

    @FXML
    void showUsers() {
        UiRouter.go("/com/library/ui/views/users_view.fxml");
    }
}

