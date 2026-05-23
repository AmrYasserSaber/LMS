package com.library.ui;

import com.library.LibraryApp;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

/**
 * Simple in-app navigation helper.
 * Keeps sidebar persistent while swapping the center content.
 */
public final class UiRouter {
    private static StackPane host;

    private UiRouter() {}

    public static void attachHost(StackPane hostPane) {
        host = hostPane;
    }

    public static void go(String viewFxmlPath) {
        try {
            Parent view = LibraryApp.loadFxml(viewFxmlPath);
            host.getChildren().setAll(view);
        } catch (Exception e) {
            throw new RuntimeException("Failed to navigate to: " + viewFxmlPath, e);
        }
    }
}

