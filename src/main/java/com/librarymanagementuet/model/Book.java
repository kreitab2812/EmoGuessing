package com.librarymanagementuet.model;

public class Book extends Document {
    private String isbn;
    private String genre;

    public Book(String documentId, String title, String author, int publicationYear, int quantity, String isbn, String genre) {
        super(documentId, title, author, publicationYear, quantity);
        this.isbn = isbn;
        this.genre = genre;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getGenre() {
        return genre;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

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

    @Override
    public void updateDetails(Document source) {
        super.updateDetails(source);

        if (source instanceof Book) {
            Book sourceBook = (Book) source;

            if (sourceBook.getIsbn() != null && !sourceBook.getIsbn().isEmpty()) {
                this.setIsbn(sourceBook.getIsbn());
            }
            if (sourceBook.getGenre() != null && !sourceBook.getGenre().isEmpty()) {
                this.setGenre(sourceBook.getGenre());
            }
        }
    }
}
