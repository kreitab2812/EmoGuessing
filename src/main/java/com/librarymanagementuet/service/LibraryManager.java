package com.librarymanagementuet.service;

import com.librarymanagementuet.model.Document;
import com.librarymanagementuet.model.User;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LibraryManager {
    private final Map<String, Document> documents = new LinkedHashMap<>();
    private final Map<String, User> users = new LinkedHashMap<>();

    private static String key(String id) {
        return id == null ? "" : id.strip().toLowerCase(Locale.ROOT);
    }

    public boolean addDocument(Document document) {
        if (document == null || key(document.getDocumentId()).isEmpty()
                || document.getTitle() == null || document.getAuthor() == null) {
            return false;
        }
        return documents.putIfAbsent(key(document.getDocumentId()), document) == null;
    }

    public boolean removeDocument(String documentId) {
        Document document = documents.get(key(documentId));
        if (document == null || users.values().stream().anyMatch(user -> user.hasBorrowed(document))) {
            return false;
        }
        documents.remove(key(documentId));
        return true;
    }

    public boolean updateDocument(Document changes) {
        if (changes == null) {
            return false;
        }
        Document document = documents.get(key(changes.getDocumentId()));
        if (document == null || document.getClass() != changes.getClass()) {
            return false;
        }
        document.updateDetails(changes);
        return true;
    }

    public Optional<Document> findDocumentById(String documentId) {
        return Optional.ofNullable(documents.get(key(documentId)));
    }

    public List<Document> findDocumentsByTitle(String title) {
        return search(title, Document::getTitle);
    }

    public List<Document> findDocumentsByAuthor(String author) {
        return search(author, Document::getAuthor);
    }

    private List<Document> search(String query, Function<Document, String> field) {
        String term = key(query);
        if (term.isEmpty()) {
            return new ArrayList<>();
        }
        return documents.values().stream()
                .filter(document -> key(field.apply(document)).contains(term))
                .collect(Collectors.toList());
    }

    public List<Document> getAllDocuments() {
        return new ArrayList<>(documents.values());
    }

    public boolean addUser(User user) {
        if (user == null || key(user.getUserId()).isEmpty() || !user.getBorrowedDocuments().isEmpty()) {
            return false;
        }
        return users.putIfAbsent(key(user.getUserId()), user) == null;
    }

    public boolean removeUser(String userId) {
        User user = users.get(key(userId));
        if (user == null || !user.getBorrowedDocuments().isEmpty()) {
            return false;
        }
        users.remove(key(userId));
        return true;
    }

    public boolean updateUser(User changes) {
        if (changes == null) {
            return false;
        }
        User user = users.get(key(changes.getUserId()));
        if (user == null) {
            return false;
        }
        if (changes.getName() != null && !changes.getName().isBlank()) {
            user.setName(changes.getName());
        }
        if (changes.getContactInfo() != null && !changes.getContactInfo().isBlank()) {
            user.setContactInfo(changes.getContactInfo());
        }
        return true;
    }

    public Optional<User> findUserById(String userId) {
        return Optional.ofNullable(users.get(key(userId)));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public boolean borrowDocument(String userId, String documentId) {
        User user = users.get(key(userId));
        Document document = documents.get(key(documentId));
        if (user == null || document == null || document.getQuantity() <= 0 || user.hasBorrowed(document)) {
            return false;
        }
        user.addBorrowedItemToList(document);
        document.setQuantity(document.getQuantity() - 1);
        return true;
    }

    public boolean returnDocument(String userId, String documentId) {
        User user = users.get(key(userId));
        Document document = documents.get(key(documentId));
        if (user == null || document == null || document.getQuantity() == Integer.MAX_VALUE
                || !user.removeBorrowedItemFromList(document)) {
            return false;
        }
        document.setQuantity(document.getQuantity() + 1);
        return true;
    }
}
