package com.librarymanagementuet.service;

import com.librarymanagementuet.model.Book;
import com.librarymanagementuet.model.Document;
import com.librarymanagementuet.model.Thesis;
import com.librarymanagementuet.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class LibraryManager {
    private List<Document> documents;
    private List<User> users;

    // Nếu muốn tự động tạo ID, có thể thêm các biến static counter ở đây
    // private static long nextDocIdSuffix = 1;
    // private static long nextUserIdSuffix = 1;

    public LibraryManager() {
        this.documents = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    // --- Quản lý Tài liệu ---

    public boolean addDocument(Document document) {
        if (document == null) {
            System.err.println("Lỗi: Không thể thêm tài liệu null.");
            return false;
        }
        // Kiểm tra ID trùng lặp. Nếu muốn tự tạo ID, logic sẽ khác.
        if (findDocumentById(document.getDocumentId()).isPresent()) {
            System.err.println("Lỗi: ID tài liệu '" + document.getDocumentId() + "' đã tồn tại.");
            return false;
        }
        if (document.getQuantity() < 0) {
            System.err.println("Lỗi: Số lượng tài liệu không thể âm.");
            return false;
        }
        this.documents.add(document);
        System.out.println("Đã thêm tài liệu: " + document.getTitle() + " (ID: " + document.getDocumentId() + ")");
        return true;
    }

    public boolean removeDocument(String documentId) {
        Optional<Document> docToRemoveOpt = findDocumentById(documentId);
        if (!docToRemoveOpt.isPresent()) {
            System.err.println("Lỗi: Không tìm thấy tài liệu với ID: " + documentId + " để xóa.");
            return false;
        }
        Document docToRemove = docToRemoveOpt.get();

        // Kiểm tra xem tài liệu có đang được ai mượn không
        for (User user : this.users) {
            if (user.getBorrowedDocuments().contains(docToRemove)) {
                System.err.println("Lỗi: Không thể xóa tài liệu '" + docToRemove.getTitle() + "' vì đang được người dùng '" + user.getName() + "' mượn.");
                return false;
            }
        }

        this.documents.remove(docToRemove);
        System.out.println("Đã xóa tài liệu: " + docToRemove.getTitle() + " (ID: " + documentId + ")");
        return true;
    }

    public boolean updateDocument(Document updatedInfoDocument) {
        if (updatedInfoDocument == null || updatedInfoDocument.getDocumentId() == null) {
            System.err.println("Lỗi: Thông tin tài liệu cập nhật không hợp lệ hoặc thiếu ID.");
            return false;
        }

        Optional<Document> existingDocOpt = findDocumentById(updatedInfoDocument.getDocumentId());
        if (!existingDocOpt.isPresent()) {
            System.err.println("Lỗi: Không tìm thấy tài liệu với ID: " + updatedInfoDocument.getDocumentId() + " để cập nhật.");
            return false;
        }

        Document existingDoc = existingDocOpt.get();

        // Sử dụng phương thức updateDetails đã định nghĩa trong Document và các lớp con
        existingDoc.updateDetails(updatedInfoDocument);

        // Nếu updatedInfoDocument là một kiểu cụ thể (Book, Thesis), và existingDoc cũng là kiểu đó,
        // phương thức updateDetails của lớp con sẽ được gọi nhờ đa hình, đã xử lý các trường riêng.
        // Ví dụ, nếu existingDoc là Book và updatedInfoDocument cũng là Book:
        if (existingDoc.getClass().equals(updatedInfoDocument.getClass())) {
            // Các thuộc tính cụ thể đã được xử lý trong existingDoc.updateDetails(updatedInfoDocument)
            // nếu bạn đã override đúng cách trong Book, Thesis.
        } else if (!existingDoc.getClass().equals(updatedInfoDocument.getClass()) &&
                (updatedInfoDocument instanceof Book || updatedInfoDocument instanceof Thesis) ){
            System.out.println("Cảnh báo: Cố gắng cập nhật chi tiết loại tài liệu cụ thể nhưng loại tài liệu hiện tại trong thư viện khác. Chỉ các trường chung được cập nhật.");
        }


        System.out.println("Đã cập nhật tài liệu: " + existingDoc.getTitle() + " (ID: " + existingDoc.getDocumentId() + ")");
        return true;
    }

    public Optional<Document> findDocumentById(String documentId) {
        if (documentId == null || documentId.trim().isEmpty()) {
            return Optional.empty();
        }
        return this.documents.stream()
                .filter(doc -> doc.getDocumentId().equalsIgnoreCase(documentId.trim()))
                .findFirst();
    }

    public List<Document> findDocumentsByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String lowerCaseTitle = title.toLowerCase().trim();
        return this.documents.stream()
                .filter(doc -> doc.getTitle().toLowerCase().contains(lowerCaseTitle))
                .collect(Collectors.toList());
    }

    public List<Document> findDocumentsByAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String lowerCaseAuthor = author.toLowerCase().trim();
        return this.documents.stream()
                .filter(doc -> doc.getAuthor().toLowerCase().contains(lowerCaseAuthor))
                .collect(Collectors.toList());
    }

    public List<Document> getAllDocuments() {
        return new ArrayList<>(this.documents);
    }

    // --- Quản lý Người dùng ---

    public boolean addUser(User user) {
        if (user == null) {
            System.err.println("Lỗi: Không thể thêm người dùng null.");
            return false;
        }
        if (findUserById(user.getUserId()).isPresent()) {
            System.err.println("Lỗi: User ID '" + user.getUserId() + "' đã tồn tại.");
            return false;
        }
        this.users.add(user);
        System.out.println("Đã thêm người dùng: " + user.getName() + " (ID: " + user.getUserId() + ")");
        return true;
    }

    public boolean removeUser(String userId) {
        Optional<User> userToRemoveOpt = findUserById(userId);
        if (!userToRemoveOpt.isPresent()) {
            System.err.println("Lỗi: Không tìm thấy người dùng với ID: " + userId + " để xóa.");
            return false;
        }
        User userToRemove = userToRemoveOpt.get();
        if (!userToRemove.getBorrowedDocuments().isEmpty()) {
            System.err.println("Lỗi: Không thể xóa người dùng '" + userToRemove.getName() + "' vì người dùng này đang mượn sách.");
            return false;
        }
        this.users.remove(userToRemove);
        System.out.println("Đã xóa người dùng: " + userToRemove.getName() + " (ID: " + userId + ")");
        return true;
    }

    public boolean updateUser(User updatedUserInfo) {
        if (updatedUserInfo == null || updatedUserInfo.getUserId() == null) {
            System.err.println("Lỗi: Thông tin người dùng cập nhật không hợp lệ hoặc thiếu User ID.");
            return false;
        }
        Optional<User> existingUserOpt = findUserById(updatedUserInfo.getUserId());
        if (!existingUserOpt.isPresent()) {
            System.err.println("Lỗi: Không tìm thấy người dùng với ID: " + updatedUserInfo.getUserId() + " để cập nhật.");
            return false;
        }
        User existingUser = existingUserOpt.get();
        if (updatedUserInfo.getName() != null && !updatedUserInfo.getName().isEmpty()) {
            existingUser.setName(updatedUserInfo.getName());
        }
        if (updatedUserInfo.getContactInfo() != null && !updatedUserInfo.getContactInfo().isEmpty()) {
            existingUser.setContactInfo(updatedUserInfo.getContactInfo());
        }
        System.out.println("Đã cập nhật thông tin người dùng: " + existingUser.getName() + " (ID: " + existingUser.getUserId() + ")");
        return true;
    }

    public Optional<User> findUserById(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            return Optional.empty();
        }
        return this.users.stream()
                .filter(user -> user.getUserId().equalsIgnoreCase(userId.trim()))
                .findFirst();
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(this.users);
    }

    // --- Quản lý Mượn/Trả Tài liệu (Đã cập nhật logic) ---

    public boolean borrowDocument(String userId, String documentId) {
        Optional<User> userOpt = findUserById(userId);
        Optional<Document> documentOpt = findDocumentById(documentId);

        if (!userOpt.isPresent()) {
            System.err.println("Lỗi mượn sách: Không tìm thấy người dùng với ID: " + userId);
            return false;
        }
        if (!documentOpt.isPresent()) {
            System.err.println("Lỗi mượn sách: Không tìm thấy tài liệu với ID: " + documentId);
            return false;
        }

        User user = userOpt.get();
        Document document = documentOpt.get();

        if (document.getQuantity() <= 0) {
            System.err.println("Lỗi mượn sách: Tài liệu '" + document.getTitle() + "' đã hết hàng.");
            return false;
        }

        // Kiểm tra xem người dùng đã mượn tài liệu này chưa (dựa trên ID tài liệu)
        // Lưu ý: user.getBorrowedDocuments() trả về một bản sao, nên contains() sẽ không hiệu quả nếu
        // danh sách được thay đổi sau khi gọi getBorrowedDocuments().
        // Thay vào đó, nên kiểm tra trực tiếp trên danh sách gốc hoặc logic contains() trong User phải đúng.
        // Hoặc, để đơn giản, có thể lặp qua user.getBorrowedDocuments()
        for (Document borrowedDoc : user.getBorrowedDocuments()) {
            if (borrowedDoc.getDocumentId().equals(document.getDocumentId())) {
                System.err.println("Lỗi mượn sách: Người dùng '" + user.getName() + "' đã mượn tài liệu '" + document.getTitle() + "' này rồi.");
                return false;
            }
        }
        // Giới hạn số lượng sách mượn (ví dụ: tối đa 5 cuốn)
        // if (user.getBorrowedDocuments().size() >= 5) {
        //     System.err.println("Lỗi mượn sách: Người dùng '" + user.getName() + "' đã mượn tối đa số lượng sách cho phép.");
        //     return false;
        // }


        document.setQuantity(document.getQuantity() - 1); // LibraryManager giảm số lượng
        user.addBorrowedItemToList(document);             // User chỉ thêm vào danh sách của mình

        System.out.println("Người dùng '" + user.getName() + "' đã mượn thành công tài liệu: '" + document.getTitle() + "'.");
        System.out.println("Số lượng còn lại của '" + document.getTitle() + "': " + document.getQuantity());
        return true;
    }

    public boolean returnDocument(String userId, String documentId) {
        Optional<User> userOpt = findUserById(userId);
        Optional<Document> documentOpt = findDocumentById(documentId); // Tìm document trong kho chung để lấy thông tin

        if (!userOpt.isPresent()) {
            System.err.println("Lỗi trả sách: Không tìm thấy người dùng với ID: " + userId);
            return false;
        }
        // Không cần kiểm tra documentOpt.isPresent() ở đây vì chúng ta sẽ kiểm tra xem user có thực sự mượn document đó không.
        // Nếu document không tồn tại trong kho thì user cũng không thể mượn nó.

        User user = userOpt.get();

        // Tìm chính xác tài liệu trong danh sách mượn của người dùng bằng ID
        // vì đối tượng 'document' từ kho chung có thể không phải là cùng một tham chiếu
        // với đối tượng trong danh sách mượn của người dùng, mặc dù chúng có cùng ID.
        Optional<Document> borrowedDocumentOpt = user.getBorrowedDocuments().stream()
                .filter(doc -> doc.getDocumentId().equals(documentId))
                .findFirst();

        if (!borrowedDocumentOpt.isPresent()) {
            System.err.println("Lỗi trả sách: Người dùng '" + user.getName() + "' không có thông tin mượn tài liệu với ID: " + documentId);
            return false;
        }

        Document documentToReturn = findDocumentById(documentId).orElse(null); // Lấy lại document từ kho để cập nhật quantity
        if (documentToReturn == null) {
            System.err.println("Lỗi trả sách: Không tìm thấy tài liệu với ID: " + documentId + " trong kho để cập nhật số lượng.");
            return false; // Lỗi hệ thống, sách user mượn không còn trong kho
        }


        if (user.removeBorrowedItemFromList(borrowedDocumentOpt.get())) { // User xóa khỏi danh sách của mình
            documentToReturn.setQuantity(documentToReturn.getQuantity() + 1); // LibraryManager tăng số lượng
            System.out.println("Người dùng '" + user.getName() + "' đã trả thành công tài liệu: '" + documentToReturn.getTitle() + "'.");
            System.out.println("Số lượng mới của '" + documentToReturn.getTitle() + "': " + documentToReturn.getQuantity());
            return true;
        } else {
            // Trường hợp này ít khi xảy ra nếu borrowedDocumentOpt.isPresent() là true
            System.err.println("Lỗi trả sách: Không thể xóa tài liệu khỏi danh sách mượn của người dùng.");
            return false;
        }
    }
}