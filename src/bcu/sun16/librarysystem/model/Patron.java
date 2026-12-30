package bcu.sun16.librarysystem.model;

import bcu.sun16.librarysystem.main.LibraryException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a library patron.
 * A patron maintains current borrowed books and loan history.
 */
public class Patron {

    private int id;
    private String name;
    private String phone;
    private String email;
    private boolean deleted;

    private final List<Book> books = new ArrayList<>();
    private final List<Loan> loanHistory = new ArrayList<>();

    private static final int MAX_BORROWED_BOOKS = 2;

    /**
     * Original constructor.
     */
    public Patron(int id, String name, String phone) {
        this(id, name, phone, "");
    }

    /**
     * Creates a patron with an email address.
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
     * @return the books currently borrowed by the patron
     */
    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    /**
     * @return all loans, including returned loans
     */
    public List<Loan> getLoanHistory() {
        return Collections.unmodifiableList(loanHistory);
    }

    /**
     * Adds a loan to the patron's loan history.
     */
    public void addLoanToHistory(Loan loan) {
        if (loan != null && !loanHistory.contains(loan)) {
            loanHistory.add(loan);
        }
    }

    /**
     * @return whether the patron has been soft deleted
     */
    public boolean isDeleted() {
        return deleted;
    }

    /**
     * Updates the patron's deleted status.
     */
    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public void checkCanborrow(Book book)
            throws LibraryException {

        if (book == null) {
            throw new LibraryException("A book is required.");
        }

        if (isDeleted()) {
            throw new LibraryException(
                    "This patron has been deleted.");
        }

        if (book.isDeleted()) {
            throw new LibraryException(
                    "This book has been deleted.");
        }

        if (book.isOnLoan()) {
            throw new LibraryException(
                    "The book is already on loan.");
        }

        if (books.size() >= MAX_BORROWED_BOOKS) {
            throw new LibraryException(
                    "A patron can borrow a maximum of two books.");
        }
    }

    public void borrowBook(Book book, LocalDate dueDate)
            throws LibraryException {

        checkCanborrow(book);

        if (dueDate == null) {
            throw new LibraryException(
                    "A due date is required.");
        }

        Loan loan = new Loan(this, book,
                LocalDate.now(), dueDate);

        borrowBook(loan);
    }

    public void borrowBook(Loan loan)
            throws LibraryException {

        if (loan == null || loan.getPatron() != this
                || loan.isReturned()
                || loan.getDueDate() == null) {

            throw new LibraryException("Invalid loan.");
        }

        Book book = loan.getBook();

        checkCanborrow(book);

        book.setLoan(loan);

        addBook(book);

        addLoanToHistory(loan);
    }

    public void renewBook(Book book, LocalDate dueDate)
            throws LibraryException {

        if (book == null || !books.contains(book)
                || !book.isOnLoan()
                || book.getLoan().getPatron() != this) {

            throw new LibraryException(
                    "The book is not on loan to this patron.");
        }

        if (dueDate == null) {
            throw new LibraryException(
                    "A due date is required.");
        }

        book.setDueDate(dueDate);
    }

    public void returnBook(Book book)
            throws LibraryException {

        if (book == null || !books.contains(book)
                || !book.isOnLoan()
                || book.getLoan().getPatron() != this) {

            throw new LibraryException(
                    "The book is not on loan to this patron.");
        }

        book.getLoan().setReturned(true);

        books.remove(book);

        book.returnToLibrary();
    }

    /**
     * Adds a book to the patron's current borrowed books.
     */
    public void addBook(Book book) {
        if (book != null && !books.contains(book)) {
            books.add(book);
        }
    }

    /**
     * @return a short description of the patron
     */
    public String getDetailsShort() {
        return "Patron #" + id + " - " + name;
    }

    /**
     * @return patron details including currently borrowed books
     */
    public String getDetailsLong() {

        StringBuilder sb = new StringBuilder();

        sb.append("Patron #").append(id).append("\n");

        sb.append("Name: ").append(name).append("\n");

        sb.append("Phone: ").append(phone).append("\n");

        sb.append("Email: ")
          .append(email.isEmpty() ? "Not provided" : email)
          .append("\n");

        sb.append("Books on loan: ").append(books.size());

        for (Book book : books) {

            sb.append("\n  - ").append(book.getDetailsShort());

            if (book.getLoan() != null) {

                sb.append(" (due ")
                  .append(book.getLoan().getDueDate())
                  .append(")");
            }
        }

        return sb.toString();
    }
}