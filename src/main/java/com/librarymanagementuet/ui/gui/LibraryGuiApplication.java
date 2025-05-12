package com.librarymanagementuet.ui.gui;

import com.librarymanagementuet.Main;
import com.librarymanagementuet.service.LibraryManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class LibraryGuiApplication extends Application {

    public static LibraryManager libraryManager; // Sẽ được gán từ lớp Main

    @Override
    public void init() throws Exception {
        // Lấy đối tượng libraryManager từ lớp Main của ứng dụng
        libraryManager = Main.libraryManager;
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        // Load FXML cho màn hình đăng nhập
        // Đảm bảo đường dẫn đến tệp FXML là chính xác
        FXMLLoader loader = new FXMLLoader(getClass().getResource("fxml/LoginScreen.fxml"));
        Parent root = loader.load();

        // Nếu bạn có LoginScreenController, bạn có thể lấy nó ở đây và truyền LibraryManager vào
        // LoginScreenController controller = loader.getController();
        // controller.setLibraryManager(libraryManager);

        primaryStage.setTitle("UET-VNU Library - Login");
        Scene scene = new Scene(root);
        // Load CSS (tùy chọn, nhưng rất nên dùng để tùy chỉnh giao diện)
        // scene.getStylesheets().add(getClass().getResource("css/login-styles.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setResizable(false); // Có thể không cho thay đổi kích thước nếu muốn
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}