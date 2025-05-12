package com.librarymanagementuet.model;

import java.util.Objects;

public abstract class Document {
    private String documentId; // Mã tài liệu duy nhất
    private String title;      // Tiêu đề
    private String author;     // Tác giả
    private int publicationYear; // Năm xuất bản
    private int quantity;        // Số lượng hiện có

    public Document(String documentId, String title, String author, int publicationYear, int quantity) {
        this.documentId = documentId;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.quantity = quantity;
    }

    // Getters
    public String getDocumentId() {
        return documentId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        } else {
            // Xem xét việc ném ra một IllegalArgumentException ở đây thay vì chỉ in lỗi
            System.err.println("Lỗi: Số lượng không thể là số âm. Đặt về 0.");
            this.quantity = 0;
        }
    }

    // Phương thức trừu tượng để hiển thị thông tin, các lớp con sẽ triển khai cụ thể
    public abstract String getInfo();

    // Phương thức để các lớp con có thể tùy chỉnh việc cập nhật chi tiết
    public void updateDetails(Document source) {
        if (source == null) return;
        // Không cho phép cập nhật ID qua phương thức này
        if (source.getTitle() != null && !source.getTitle().isEmpty()) {
            this.setTitle(source.getTitle());
        }
        if (source.getAuthor() != null && !source.getAuthor().isEmpty()) {
            this.setAuthor(source.getAuthor());
        }
        if (source.getPublicationYear() > 0) { // Năm xuất bản hợp lệ
            this.setPublicationYear(source.getPublicationYear());
        }
        this.setQuantity(source.getQuantity());
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false; // Có thể cần xem xét lại nếu muốn so sánh các kiểu Document khác nhau dựa trên ID
        Document document = (Document) o;
        return Objects.equals(documentId, document.documentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(documentId);
    }

    @Override
    public String toString() {
        return "Document ID: " + documentId + ", Title: '" + title + "'";
    }
}