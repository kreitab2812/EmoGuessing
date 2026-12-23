package com.librarymanagementuet.ui.gui;

import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class LoginScreenTest {
    @Test
    @EnabledIfSystemProperty(named = "test.gui", matches = "true")
    void opensLoginScreenWithResourcesAndActions() throws Exception {
        FutureTask<Void> check = new FutureTask<>(() -> {
            Stage stage = new Stage();
            try {
                new LibraryGuiApplication().start(stage);
                Parent root = stage.getScene().getRoot();
                assertFalse(root.getStylesheets().isEmpty());
                assertFalse(((ImageView) root.lookup("#logoRightImageView")).getImage().isError());
                Label message = (Label) root.lookup("#loginMessageLabel");
                ((Button) root.lookup("#signInButton")).fire();
                assertTrue(message.getText().contains("để trống"));
                ((Button) root.lookup("#signUpButton")).fire();
                assertTrue(message.getText().contains("đăng ký"));
            } finally {
                stage.close();
            }
            return null;
        });
        Platform.startup(check);
        try {
            check.get(20, TimeUnit.SECONDS);
        } finally {
            Platform.exit();
        }
    }
}
