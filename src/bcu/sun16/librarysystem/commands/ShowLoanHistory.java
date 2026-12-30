package bcu.sun16.librarysystem.commands;

import bcu.sun16.librarysystem.main.LibraryException;
import bcu.sun16.librarysystem.model.Library;
import bcu.sun16.librarysystem.model.Loan;
import bcu.sun16.librarysystem.model.Patron;

import java.time.LocalDate;
import java.util.List;

/**
 * Command that prints every loan of a patron, including returned ones (8.1).
 */
public class ShowLoanHistory implements Command {

    private final int patronId;

    public ShowLoanHistory(int patronId) {
        this.patronId = patronId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Patron patron = library.getPatronByID(patronId);
        if (patron.isDeleted()) {
            throw new LibraryException("There is no such patron with that ID.");
        }
        List<Loan> history = patron.getLoanHistory();
        System.out.println("Loan history for " + patron.getDetailsShort());
        for (Loan loan : history) {
            System.out.println("  Loan #" + loan.getId() + " - " + loan.getBook().getDetailsShort()
                    + " | borrowed " + loan.getStartDate()
                    + " | due " + loan.getDueDate()
                    + " | " + (loan.isReturned() ? "RETURNED" : "ON LOAN"));
        }
        System.out.println(history.size() + " loan(s)");
    }
}
