package com.librarymanagementuet.ui.gui.controller;

import com.librarymanagementuet.service.LibraryManager;
import com.librarymanagementuet.ui.gui.LibraryGuiApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView; // Thêm import này
// import javafx.scene.image.Image; // Chỉ cần nếu bạn load ảnh từ code controller

public class LoginScreenController {

    @FXML
    private ImageView logoLeftImageView;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button signInButton;

    // Khai báo ImageView cho logo bên phải nếu bạn đặt fx:id cho nó trong FXML
    @FXML
    private ImageView logoRightImageView; // Tên này phải khớp với fx:id trong FXML

    @FXML
    private Button signUpButton;

    @FXML
    private Label loginMessageLabel;

    private LibraryManager libraryManager;

    public void initialize() {
        this.libraryManager = LibraryGuiApplication.libraryManager;
        if (this.libraryManager == null) {
            loginMessageLabel.setText("Lỗi: LibraryManager chưa được khởi tạo.");
        }

        // Bạn không cần load ảnh ở đây nếu đã đặt url trong FXML
        // Chỉ cần nếu bạn muốn load động hoặc chưa đặt trong FXML:
        /*
        try {
            Image logo = new Image(getClass().getResourceAsStream("/com/librarymanagementuet/ui/gui/images/logo_uet_vnu.png"));
            if (logoRightImageView != null) { // Kiểm tra null phòng trường hợp fx:id chưa được tiêm
                logoRightImageView.setImage(logo);
            }
        } catch (Exception e) {
            System.err.println("Không thể tải ảnh logo từ controller: " + e.getMessage());
            // e.printStackTrace();
        }
        */
    }

    @FXML
    void handleSignInButtonAction(ActionEvent event) {
        // ... (logic đăng nhập như cũ) ...
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            loginMessageLabel.setText("Tên đăng nhập và mật khẩu không được để trống.");
            return;
        }
        // ... (phần còn lại của logic đăng nhập) ...
    }

    @FXML
    void handleSignUpButtonAction(ActionEvent event) {
        System.out.println("Nút Sign Up được nhấn. Chuyển đến màn hình đăng ký (chưa triển khai).");
    }


}

