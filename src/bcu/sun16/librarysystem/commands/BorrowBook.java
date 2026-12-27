
package bcu.sun16.librarysystem.commands;

import bcu.sun16.librarysystem.model.Book;
import bcu.sun16.librarysystem.model.Patron;
import bcu.sun16.librarysystem.model.Loan;
import bcu.sun16.librarysystem.model.Library;
import bcu.sun16.librarysystem.main.LibraryException;

import java.time.LocalDate;

public class BorrowBook implements Command {

    private final int patronId;
    private final int bookId;

    public BorrowBook(int patronId, int bookId) {
        this.patronId = patronId;
        this.bookId = bookId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate)
            throws LibraryException {

        Patron patron = library.getPatronByID(patronId);
        Book book = library.getBookByID(bookId);
        
        patron.checkCanborrow(book);

        int maxId = 0;

        for (Patron member : library.getPatrons()) {
            for (Loan existing : member.getLoanHistory()) {
                maxId = Math.max(maxId, existing.getId());
            }
        }

        LocalDate dueDate = currentDate.plusDays(
                library.getLoanPeriod());

        Loan loan = new Loan(maxId + 1, patron,
                book, currentDate, dueDate);

        patron.borrowBook(loan);

        System.out.println("Book borrowed. Due date: "
                + dueDate);
    }
}
