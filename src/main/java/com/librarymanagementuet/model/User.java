package com.librarymanagementuet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class User {
    private final String userId;
    private String name;
    private String contactInfo;
    private final List<Document> borrowedDocuments;

    public User(String userId, String name, String contactInfo) {
        this.userId = userId == null ? null : userId.strip();
        this.name = name;
        this.contactInfo = contactInfo;
        this.borrowedDocuments = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public List<Document> getBorrowedDocuments() {
        return new ArrayList<>(borrowedDocuments);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public boolean hasBorrowed(Document document) {
        return borrowedDocuments.contains(document);
    }

    public void addBorrowedItemToList(Document doc) {
        if (doc != null && !this.borrowedDocuments.contains(doc)) {
            this.borrowedDocuments.add(doc);
        }
    }

    public boolean removeBorrowedItemFromList(Document doc) {
        if (doc != null) {
            return this.borrowedDocuments.remove(doc);
        }
        return false;
    }

    public String getUserInfo() {
        StringBuilder info = new StringBuilder();
        info.append("User ID: ").append(userId).append("\n");
        info.append("Name: ").append(name).append("\n");
        info.append("Contact: ").append(contactInfo).append("\n");
        info.append("Borrowed Documents (").append(borrowedDocuments.size()).append("):\n");
        if (borrowedDocuments.isEmpty()) {
            info.append("  None\n");
        } else {
            for (Document doc : borrowedDocuments) {
                info.append("  - ").append(doc.getTitle()).append(" (ID: ").append(doc.getDocumentId()).append(")\n");
            }
        }
        return info.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(userId, user.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }

    @Override
    public String toString() {
        return "User ID: " + userId + ", Name: '" + name + "'";
    }
}
