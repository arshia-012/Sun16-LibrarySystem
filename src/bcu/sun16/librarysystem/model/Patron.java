package bcu.cmp5332.librarysystem.model;

import bcu.cmp5332.librarysystem.main.LibraryException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a library patron (member).
 * <p>
 * A patron keeps two separate lists: the books they currently have on loan
 * ({@link #getBooks()}) and every loan they have ever had, including returned
 * ones ({@link #getLoanHistory()}).
 */
public class Patron {

    private int id;
    private String name;
    private String phone;
    private String email;
    private boolean deleted;
    private final List<Book> books = new ArrayList<>();
    private final List<Loan> loanHistory = new ArrayList<>();

    /**
     * Original constructor (kept so older code still compiles).
     * Calls the new constructor with an empty email.
     *
     * @param id    the patron ID
     * @param name  the patron's name
     * @param phone the patron's phone number
     */
    public Patron(int id, String name, String phone) {
        this(id, name, phone, "");
    }

    /**
     * Creates a patron with an email address.
     *
     * @param id    the patron ID
     * @param name  the patron's name
     * @param phone the patron's phone number
     * @param email the patron's email address (may be empty)
     */
    public Patron(int id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = (email == null) ? "" : email;
        this.deleted = false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    /**
     * @return the books the patron currently has on loan (read-only view)
     */
    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    /**
     * @return every loan of this patron, including returned ones (read-only view)
     */
    public List<Loan> getLoanHistory() {
        return Collections.unmodifiableList(loanHistory);
    }

    /**
     * Adds a loan to the patron's history. A loan is only stored once.
     *
     * @param loan the loan to record
     */
    public void addLoanToHistory(Loan loan) {
        if (loan != null && !loanHistory.contains(loan)) {
            loanHistory.add(loan);
        }
    }

    /**
     * @return true if this patron has been soft deleted
     */
    public boolean isDeleted() {
        return deleted;
    }

    /**
     * Marks this patron as deleted (soft delete) or restores them.
     *
     * @param deleted the new deleted flag
     */
    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    /**
     * Records that the patron has borrowed a book. The Loan itself is created
     * by the borrow command; this method only updates the patron's list.
     *
     * @param book    the book being borrowed
     * @param dueDate the due date of the loan
     * @throws LibraryException if the book is null, the due date is null or the
     *                          patron already has this book
     */
    public void borrowBook(Book book, LocalDate dueDate) throws LibraryException {
        if (book == null || dueDate == null) {
            throw new LibraryException("A book and a due date are required.");
        }
        if (books.contains(book)) {
            throw new LibraryException("Patron #" + id + " has already borrowed book #" + book.getId() + ".");
        }
        addBook(book);
    }

    /**
     * Renews a book the patron has borrowed by moving its loan's due date.
     *
     * @param book    the book to renew
     * @param dueDate the new due date
     * @throws LibraryException if the patron does not have the book on loan
     */
    public void renewBook(Book book, LocalDate dueDate) throws LibraryException {
        if (book == null || !books.contains(book) || book.getLoan() == null) {
            throw new LibraryException("Patron #" + id + " has not borrowed that book.");
        }
        if (dueDate == null) {
            throw new LibraryException("A due date is required.");
        }
        book.getLoan().setDueDate(dueDate);
    }

    /**
     * Removes a book from the patron's current books. The loan stays in the
     * loan history.
     *
     * @param book the book being returned
     * @throws LibraryException if the patron does not have the book on loan
     */
    public void returnBook(Book book) throws LibraryException {
        if (book == null || !books.remove(book)) {
            throw new LibraryException("Patron #" + id + " has not borrowed that book.");
        }
    }

    /**
     * Adds a book to the patron's current books (ignored if already there).
     *
     * @param book the book to add
     */
    public void addBook(Book book) {
        if (book != null && !books.contains(book)) {
            books.add(book);
        }
    }

    /**
     * @return a one-line description of the patron
     */
    public String getDetailsShort() {
        return "Patron #" + id + " - " + name;
    }

    /**
     * @return a multi-line description including the books currently on loan
     */
    public String getDetailsLong() {
        StringBuilder sb = new StringBuilder();
        sb.append("Patron #").append(id).append("\n");
        sb.append("Name: ").append(name).append("\n");
        sb.append("Phone: ").append(phone).append("\n");
        sb.append("Email: ").append(email.isEmpty() ? "Not provided" : email).append("\n");
        sb.append("Books on loan: ").append(books.size());
        for (Book book : books) {
            sb.append("\n  - ").append(book.getDetailsShort());
            if (book.getLoan() != null) {
                sb.append(" (due ").append(book.getLoan().getDueDate()).append(")");
            }
        }
        return sb.toString();
    }
}
