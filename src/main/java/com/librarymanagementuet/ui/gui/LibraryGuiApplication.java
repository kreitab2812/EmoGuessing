package com.librarymanagementuet.ui.gui;

import com.librarymanagementuet.ui.gui.login.LoginScreenController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class LibraryGuiApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(
                LoginScreenController.class.getResource("LoginScreen.fxml"), "Thiếu LoginScreen.fxml"));
        stage.setTitle("UET-VNU Library - Login");
        stage.setScene(new Scene(root));
        stage.setResizable(false);
        stage.show();
    }
}
