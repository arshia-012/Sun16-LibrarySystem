
package bcu.sun16.librarysystem.commands;

import bcu.sun16.librarysystem.model.Book;
import bcu.sun16.librarysystem.model.Patron;
import bcu.sun16.librarysystem.model.Library;
import bcu.sun16.librarysystem.main.LibraryException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnBook implements Command {

    private final int patronId;
    private final int bookId;

    public ReturnBook(int patronId, int bookId) {
        this.patronId = patronId;
        this.bookId = bookId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate)
            throws LibraryException {

        Patron patron = library.getPatronByID(patronId);
        Book book = library.getBookByID(bookId);

        LocalDate dueDate = book.getDueDate();

        patron.returnBook(book);

        System.out.println("Book returned.");

        if (currentDate.isAfter(dueDate)) {

            long overdueDays = ChronoUnit.DAYS.between(
                    dueDate, currentDate);

            System.out.println("Book is overdue by "
                    + overdueDays + " day(s).");
        }
    }
}
