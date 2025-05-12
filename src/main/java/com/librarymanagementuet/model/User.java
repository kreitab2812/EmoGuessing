package com.librarymanagementuet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class User {
    private String userId;
    private String name;
    private String contactInfo; // Ví dụ: email hoặc số điện thoại
    private List<Document> borrowedDocuments; // Danh sách các tài liệu đang mượn

    public User(String userId, String name, String contactInfo) {
        this.userId = userId;
        this.name = name;
        this.contactInfo = contactInfo;
        this.borrowedDocuments = new ArrayList<>();
    }

    // Getters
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
        // Trả về bản sao để bảo vệ danh sách gốc khỏi bị thay đổi từ bên ngoài trực tiếp
        return new ArrayList<>(borrowedDocuments);
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    /**
     * Chỉ thêm tài liệu vào danh sách mượn của người dùng.
     * Việc kiểm tra logic và thay đổi số lượng sẽ do LibraryManager xử lý.
     * @param doc Tài liệu được thêm vào danh sách.
     */
    public void addBorrowedItemToList(Document doc) {
        if (doc != null && !this.borrowedDocuments.contains(doc)) {
            this.borrowedDocuments.add(doc);
        }
    }

    /**
     * Chỉ xóa tài liệu khỏi danh sách mượn của người dùng.
     * Việc kiểm tra logic và thay đổi số lượng sẽ do LibraryManager xử lý.
     * @param doc Tài liệu cần xóa khỏi danh sách.
     * @return true nếu tài liệu được tìm thấy và xóa thành công, false nếu không.
     */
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