package com.librarymanagementuet.service;

import com.librarymanagementuet.model.Book;
import com.librarymanagementuet.model.Thesis;
import com.librarymanagementuet.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LibraryManagerTest {
    private final LibraryManager library = new LibraryManager();
    private final User user = new User(" U1 ", "An", "an@example.org");
    private final Book book = new Book(" B1 ", "Java", "Bình", 2022, 2, "123", "CNTT");
    private final Thesis thesis = new Thesis("T1", "JavaFX", "An", 2023, 1, "UI", "Lan");

    @BeforeEach
    void prepare() {
        assertTrue(library.addUser(user));
        assertTrue(library.addDocument(book));
        assertTrue(library.addDocument(thesis));
    }

    @Test
    void rejectsInvalidAndDuplicateIds() {
        assertFalse(library.addUser(new User(null, "An", "")));
        assertFalse(library.addUser(new User("u1", "An", "")));
        assertFalse(library.addDocument(new Book(" ", "X", "Y", 2020, 1, "", "")));
        assertFalse(library.addDocument(new Thesis("b1", "X", "Y", 2020, 1, "", "")));
        assertSame(book, library.findDocumentById(" b1 ").orElseThrow());
    }

    @Test
    void returnsOnceRegardlessOfIdFormatting() {
        assertTrue(library.borrowDocument("u1", "B1"));
        assertFalse(library.borrowDocument("U1", "b1"));
        assertEquals(1, book.getQuantity());
        assertFalse(library.removeUser("U1"));
        assertFalse(library.removeDocument("b1"));
        assertTrue(library.returnDocument(" U1 ", " b1 "));
        assertFalse(library.returnDocument("U1", "B1"));
        assertEquals(2, book.getQuantity());
        assertTrue(library.removeDocument("B1"));
        assertTrue(library.removeUser("u1"));
    }

    @Test
    void preventsOverbookingAndReturnsFromAnotherUser() {
        library.addUser(new User("U2", "Hoa", ""));
        assertTrue(library.borrowDocument("U1", "T1"));
        assertFalse(library.borrowDocument("U2", "T1"));
        assertFalse(library.returnDocument("U2", "T1"));
        assertEquals(0, thesis.getQuantity());
        assertEquals(List.of(thesis), user.getBorrowedDocuments());
    }

    @Test
    void searchesBothTypesInInsertionOrder() {
        assertEquals(List.of(book, thesis), library.findDocumentsByTitle(" JAVA "));
        assertEquals(List.of(book), library.findDocumentsByAuthor("BÌNH"));
        assertTrue(library.findDocumentsByTitle(null).isEmpty());
        library.getAllDocuments().clear();
        assertEquals(2, library.getAllDocuments().size());
    }

    @Test
    void updatesOnlyMatchingTypes() {
        assertFalse(library.updateDocument(new Thesis("B1", "X", "Y", 2024, 0, "", "")));
        assertEquals("Java", book.getTitle());
        assertEquals(2, book.getQuantity());
        assertTrue(library.updateDocument(new Book("b1", "Java 17", "An", 2024, 1, "456", "IT")));
        assertEquals("456", book.getIsbn());
        assertTrue(library.updateDocument(new Thesis("T1", "FX", "An", 2024, 1, "UI", "Hà")));
        assertEquals("Hà", thesis.getSupervisor());
    }

    @Test
    void changingContactKeepsLoans() {
        library.borrowDocument("U1", "B1");
        assertTrue(library.updateUser(new User("u1", "", "new@example.org")));
        assertEquals("An", user.getName());
        assertEquals("new@example.org", user.getContactInfo());
        assertTrue(user.hasBorrowed(book));
    }

    @Test
    void rejectsNegativeStock() {
        assertThrows(IllegalArgumentException.class, () -> book.setQuantity(-1));
        assertEquals(2, book.getQuantity());
        assertThrows(IllegalArgumentException.class, () -> new Book("B2", "X", "Y", 2023, -1, "", ""));
    }
}
