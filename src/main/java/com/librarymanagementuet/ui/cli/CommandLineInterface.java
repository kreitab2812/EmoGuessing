package com.librarymanagementuet.ui.cli;

import com.librarymanagementuet.service.LibraryManager;
// Import các lớp model nếu cần để tạo đối tượng mới
import com.librarymanagementuet.model.Book; // Ví dụ
import com.librarymanagementuet.model.Document;

import java.util.List;
import java.util.Scanner;

public class CommandLineInterface {
    private LibraryManager libraryManager;
    private Scanner scanner;

    public CommandLineInterface(LibraryManager libraryManager) {
        this.libraryManager = libraryManager;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số!");
                continue;
            }

            switch (choice) {
                case 1:
                    addDocument();
                    break;
                case 2:
                    displayAllDocuments();
                    break;
                case 0:
                    running = false;
                    System.out.println("Đang thoát ứng dụng...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại.");
            }
        }
        scanner.close();
    }

    private void showMenu() {
        System.out.println("\n--- Library Menu ---");
        System.out.println("1. Thêm tài liệu mới");
        System.out.println("2. Hiển thị tất cả tài liệu");
        // Thêm các lựa chọn khác ở đây
        System.out.println("0. Thoát");
        System.out.print("Nhập lựa chọn của bạn: ");
    }

    private void addDocument() {
        System.out.println("--- Thêm tài liệu mới ---");
        System.out.print("Nhập ID tài liệu: ");
        String id = scanner.nextLine();
        // Kiểm tra ID trùng lặp (có thể thêm vào LibraryManager)
        if(libraryManager.findDocumentById(id).isPresent()){
            System.out.println("Lỗi: ID tài liệu đã tồn tại!");
            return;
        }
        System.out.print("Nhập tiêu đề: ");
        String title = scanner.nextLine();
        System.out.print("Nhập tác giả: ");
        String author = scanner.nextLine();
        System.out.print("Nhập năm xuất bản: ");
        int year = Integer.parseInt(scanner.nextLine()); // Cần try-catch
        System.out.print("Nhập số lượng: ");
        int quantity = Integer.parseInt(scanner.nextLine()); // Cần try-catch

        // Hiện tại chỉ hỗ trợ thêm Book làm ví dụ
        System.out.print("Nhập ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Nhập thể loại: ");
        String genre = scanner.nextLine();

        Book newBook = new Book(id, title, author, year, quantity, isbn, genre);
        if (libraryManager.addDocument(newBook)) {
            System.out.println("Thêm sách thành công!");
        } else {
            System.out.println("Thêm sách thất bại."); // Lý do đã được in trong LibraryManager
        }
    }

    private void displayAllDocuments() {
        System.out.println("\n--- Danh sách tất cả tài liệu ---");
        List<Document> documents = libraryManager.getAllDocuments();
        if (documents.isEmpty()) {
            System.out.println("Thư viện hiện không có tài liệu nào.");
        } else {
            for (Document doc : documents) {
                System.out.println(doc.getInfo()); // Sử dụng getInfo() để hiển thị đa hình
                System.out.println("--------------------");
            }
        }
    }
}