package com.librarymanagementuet;

import com.librarymanagementuet.service.LibraryManager;
import com.librarymanagementuet.ui.cli.CommandLineInterface;
import com.librarymanagementuet.ui.gui.LibraryGuiApplication;
import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        if (args.length == 1 && "--cli".equals(args[0])) {
            new CommandLineInterface(new LibraryManager()).start();
            return;
        }
        Application.launch(LibraryGuiApplication.class, args);
    }
}
