package bcu.sun16.librarysystem.commands;

import bcu.sun16.librarysystem.gui.MainWindow;
import bcu.sun16.librarysystem.model.Library;
import bcu.sun16.librarysystem.main.LibraryException;
import java.time.LocalDate;

public class LoadGUI implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        new MainWindow(library);
    }
    
}
 