package com.librarymanagementuet.ui.cli;

import com.librarymanagementuet.service.LibraryManager;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CommandLineInterfaceTest {
    @Test
    void retriesNumbersAndStopsOnIncompleteInput() {
        LibraryManager library = new LibraryManager();
        Scanner input = new Scanner("1\nB1\nJava\nAn\nx\n2023\n-1\n2\n123\nIT\n2\n1\nB2\n");
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        new CommandLineInterface(library, input, new PrintStream(output)).start();
        assertEquals(1, library.getAllDocuments().size());
        assertEquals(2, library.findDocumentById("B1").orElseThrow().getQuantity());
        assertTrue(output.toString().contains("Java"));
    }
}
