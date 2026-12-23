package com.librarymanagementuet.ui.gui.login;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginScreenController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label loginMessageLabel;

    @FXML
    private void handleSignInButtonAction() {
        if (usernameField.getText().isBlank() || passwordField.getText().isEmpty()) {
            loginMessageLabel.setText("Tên đăng nhập và mật khẩu không được để trống.");
        } else {
            loginMessageLabel.setText("Bản demo chưa hỗ trợ đăng nhập.");
        }
    }

    @FXML
    private void handleSignUpButtonAction() {
        loginMessageLabel.setText("Bản demo chưa hỗ trợ đăng ký.");
    }
}
