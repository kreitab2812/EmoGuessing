package com.librarymanagementuet.ui.cli;

import com.librarymanagementuet.model.Book;
import com.librarymanagementuet.model.Document;
import com.librarymanagementuet.service.LibraryManager;

import java.io.PrintStream;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CommandLineInterface {
    private final LibraryManager library;
    private final Scanner input;
    private final PrintStream output;

    public CommandLineInterface(LibraryManager library) {
        this(library, new Scanner(System.in), System.out);
    }

    CommandLineInterface(LibraryManager library, Scanner input, PrintStream output) {
        this.library = library;
        this.input = input;
        this.output = output;
    }

    public void start() {
        try {
            while (true) {
                output.println("\n--- Thư viện UET ---");
                output.println("1. Thêm sách");
                output.println("2. Hiển thị tất cả tài liệu");
                output.println("0. Thoát");
                switch (read("Lựa chọn")) {
                    case "1":
                        addBook();
                        break;
                    case "2":
                        displayAllDocuments();
                        break;
                    case "0":
                        return;
                    default:
                        output.println("Lựa chọn không hợp lệ.");
                }
            }
        } catch (NoSuchElementException endOfInput) {
            output.println();
        }
    }

    private String read(String label) {
        output.print(label + ": ");
        return input.nextLine().strip();
    }

    private int readNumber(String label, int minimum) {
        while (true) {
            try {
                int value = Integer.parseInt(read(label));
                if (value >= minimum) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Dùng chung thông báo với trường hợp nằm ngoài phạm vi.
            }
            output.println("Vui lòng nhập số nguyên từ " + minimum + " trở lên.");
        }
    }

    private void addBook() {
        String id = read("Mã tài liệu");
        if (id.isEmpty() || library.findDocumentById(id).isPresent()) {
            output.println("Mã tài liệu trống hoặc đã tồn tại.");
            return;
        }
        String title = read("Tiêu đề");
        String author = read("Tác giả");
        int year = readNumber("Năm xuất bản", 1);
        int quantity = readNumber("Số lượng", 0);
        Book book = new Book(id, title, author, year, quantity, read("ISBN"), read("Thể loại"));
        output.println(library.addDocument(book) ? "Thêm sách thành công!" : "Thêm sách thất bại.");
    }

    private void displayAllDocuments() {
        List<Document> documents = library.getAllDocuments();
        if (documents.isEmpty()) {
            output.println("Thư viện hiện không có tài liệu nào.");
        }
        for (Document document : documents) {
            output.println(document.getInfo());
        }
    }
}
