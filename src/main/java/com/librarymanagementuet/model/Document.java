package com.librarymanagementuet.model;

import java.util.Objects;

public abstract class Document {
    private final String documentId;
    private String title;
    private String author;
    private int publicationYear;
    private int quantity;

    public Document(String documentId, String title, String author, int publicationYear, int quantity) {
        this.documentId = documentId == null ? null : documentId.strip();
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        setQuantity(quantity);
    }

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

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public final void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Số lượng không thể âm.");
        }
        this.quantity = quantity;
    }

    public abstract String getInfo();

    public void updateDetails(Document source) {
        if (source == null) return;

        if (source.getTitle() != null && !source.getTitle().isEmpty()) {
            this.setTitle(source.getTitle());
        }
        if (source.getAuthor() != null && !source.getAuthor().isEmpty()) {
            this.setAuthor(source.getAuthor());
        }
        if (source.getPublicationYear() > 0) {
            this.setPublicationYear(source.getPublicationYear());
        }
        this.setQuantity(source.getQuantity());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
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
