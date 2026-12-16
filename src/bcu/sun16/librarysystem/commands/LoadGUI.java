package bcu.sun16.librarysystem.commands;

import java.time.LocalDate;

import bcu.sun16.librarysystem.gui.MainWindow;
import bcu.sun16.librarysystem.main.LibraryException;
import bcu.sun16.librarysystem.model.Library;

public class LoadGUI implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        new MainWindow(library);
    }
    
}
 