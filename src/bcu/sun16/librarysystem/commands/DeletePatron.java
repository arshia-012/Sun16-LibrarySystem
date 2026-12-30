package bcu.cmp5332.librarysystem.commands;

import bcu.cmp5332.librarysystem.main.LibraryException;
import bcu.cmp5332.librarysystem.model.Library;
import bcu.cmp5332.librarysystem.model.Patron;

import java.time.LocalDate;

/**
 * Command that soft deletes a patron: the patron is only flagged as deleted,
 * so the record stays in patrons.txt but disappears from the normal views.
 */
public class DeletePatron implements Command {

    private final int patronId;

    /**
     * @param patronId the ID of the patron to delete
     */
    public DeletePatron(int patronId) {
        this.patronId = patronId;
    }

    /**
     * Soft deletes the patron.
     *
     * @param library     the library holding the patron
     * @param currentDate the current date (not used)
     * @throws LibraryException if the patron does not exist, is already deleted
     *                          or still has books on loan
     */
    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Patron patron = library.getPatronByID(patronId);
        if (patron.isDeleted()) {
            throw new LibraryException("Patron #" + patronId + " is already deleted.");
        }
        if (!patron.getBooks().isEmpty()) {
            throw new LibraryException("Patron #" + patronId + " still has "
                    + patron.getBooks().size() + " book(s) on loan and cannot be deleted.");
        }
        patron.setDeleted(true);
        System.out.println("Patron #" + patronId + " deleted.");
    }
}
