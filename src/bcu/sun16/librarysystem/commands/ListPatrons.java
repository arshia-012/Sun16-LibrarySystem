package bcu.sun16.librarysystem.commands;

import bcu.sun16.librarysystem.main.LibraryException;
import bcu.sun16.librarysystem.model.Library;
import bcu.sun16.librarysystem.model.Patron;

import java.time.LocalDate;
import java.util.List;

/**
 * Command that lists all active (not deleted) patrons.
 */
public class ListPatrons implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        List<Patron> patrons = library.getActivePatrons();
        for (Patron patron : patrons) {
            System.out.println(patron.getDetailsShort()
                    + " - Phone: " + patron.getPhone()
                    + " - Email: " + (patron.getEmail().isEmpty() ? "-" : patron.getEmail())
                    + " - Books on loan: " + patron.getBooks().size());
        }
        System.out.println(patrons.size() + " patron(s)");
    }
}
