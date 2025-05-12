package com.librarymanagementuet.model;

public class Book extends Document {
    private String isbn;
    private String genre; // Thể loại

    public Book(String documentId, String title, String author, int publicationYear, int quantity, String isbn, String genre) {
        super(documentId, title, author, publicationYear, quantity); // Gọi constructor của lớp cha Document
        this.isbn = isbn;
        this.genre = genre;
    }

    // Getters cho các thuộc tính riêng của Book
    public String getIsbn() {
        return isbn;
    }

    public String getGenre() {
        return genre;
    }

    // Setters cho các thuộc tính riêng của Book
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    /**
     * Ghi đè phương thức getInfo() để cung cấp thông tin chi tiết của Sách.
     */
    @Override
    public String getInfo() {
        return "Book {\n" +
                "  Document ID: " + getDocumentId() + "\n" +
                "  Title: '" + getTitle() + "'\n" +
                "  Author: '" + getAuthor() + "'\n" +
                "  Publication Year: " + getPublicationYear() + "\n" +
                "  Quantity: " + getQuantity() + "\n" +
                "  ISBN: '" + getIsbn() + "'\n" +
                "  Genre: '" + getGenre() + "'\n" +
                "}";
    }

    /**
     * Ghi đè phương thức updateDetails để cập nhật các thông tin chung từ Document
     * và các thông tin riêng của Book.
     */
    @Override
    public void updateDetails(Document source) {
        super.updateDetails(source); // Gọi phương thức của lớp cha để cập nhật các trường chung

        // Kiểm tra xem source có phải là một đối tượng Book không
        if (source instanceof Book) {
            Book sourceBook = (Book) source; // Ép kiểu source thành Book

            // Cập nhật các trường riêng của Book
            if (sourceBook.getIsbn() != null && !sourceBook.getIsbn().isEmpty()) {
                this.setIsbn(sourceBook.getIsbn());
            }
            if (sourceBook.getGenre() != null && !sourceBook.getGenre().isEmpty()) {
                this.setGenre(sourceBook.getGenre());
            }
        }
    }
}