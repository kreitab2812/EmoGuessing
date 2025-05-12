package com.librarymanagementuet;

import com.librarymanagementuet.service.LibraryManager;
import com.librarymanagementuet.ui.gui.LibraryGuiApplication; // Import lớp JavaFX Application
import javafx.application.Application;

public class Main {
    // Biến libraryManager phải là public static để các lớp khác (trong package khác) có thể truy cập
    public static LibraryManager libraryManager;

    public static void main(String[] args) {
        // 1. Khởi tạo LibraryManager
        libraryManager = new LibraryManager();

        // (Tùy chọn) Khởi tạo một số dữ liệu mẫu cho LibraryManager để test
        // Ví dụ:
        // libraryManager.addUser(new com.librarymanagementuet.model.User("admin", "Admin User", "admin@uet.vnu.edu.vn"));
        // com.librarymanagementuet.model.Book sampleBook = new com.librarymanagementuet.model.Book(
        // "B001", "Lập trình Java cơ bản", "Giáo trình UET", 2023, 10, "978-1234567890", "Giáo trình");
        // libraryManager.addDocument(sampleBook);


        // 2. Khởi chạy ứng dụng JavaFX
        // Phương thức launch() của Application sẽ gọi đến init() và start() của LibraryGuiApplication
        Application.launch(LibraryGuiApplication.class, args);
    }
}