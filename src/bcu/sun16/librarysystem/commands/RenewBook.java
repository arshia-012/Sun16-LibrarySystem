
package bcu.sun16.librarysystem.commands;

import bcu.sun16.librarysystem.model.Book;
import bcu.sun16.librarysystem.model.Patron;
import bcu.sun16.librarysystem.model.Library;
import bcu.sun16.librarysystem.main.LibraryException;

import java.time.LocalDate;

public class RenewBook implements Command {

    private final int patronId;
    private final int bookId;

    public RenewBook(int patronId, int bookId) {
        this.patronId = patronId;
        this.bookId = bookId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate)
            throws LibraryException {

        Patron patron = library.getPatronByID(patronId);
        Book book = library.getBookByID(bookId);

        if (!book.isOnLoan()
                || book.getLoan().getPatron() != patron) {

            throw new LibraryException(
                    "The book is not on loan to this patron.");
        }

        LocalDate newDueDate = book.getDueDate()
                .plusDays(library.getLoanPeriod());

        patron.renewBook(book, newDueDate);

        System.out.println("Loan renewed. New due date: "
                + newDueDate);
    }
}
