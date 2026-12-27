package bcu.sun16.librarysystem.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bcu.sun16.librarysystem.main.LibraryException;

public class Patron {
    
    private int id;
    private String name;
    private String phone;
    private final List<Book> books = new ArrayList<>();
    
    private static final int MAX_BORROWED_BOOKS = 2;
    
    public void checkCanborrow(Book book) throws LibraryException{
    	if (isDeleted()) {
    		throw new LibraryException("This patron has been deleted!");
    	}
    	
    	if (book.isDeleted()) {
    		throw new LibraryException("This book has been deleted!");
    	}
    	
    	if(book.isOnLoan()) {
    		throw new LibraryException("The book is already on loan!");
    		
    	}
    	
    	if (books.size() >= MAX_BORROWED_BOOKS) {
    		throw new LibraryException("A patron can borrow a maximum of two books.");
    	}
    }
    
    public void borrowBook(Book book, LocalDate dueDate)
            throws LibraryException {
    	checkCanborrow(book);

        Loan loan = new Loan(this, book,
                LocalDate.now(), dueDate);

        borrowBook(loan);
    }

    public void borrowBook(Loan loan)
            throws LibraryException {

        Book book = loan.getBook();

        if (loan.getPatron() != this || loan.isReturned()) {
            throw new LibraryException("Invalid loan.");
        }
        
        checkCanborrow(book);
        book.setLoan(loan);
        addBook(book);
        addLoanToHistory(loan);

        if (book.isOnLoan()) {
            throw new LibraryException(
                    "The book is already on loan.");
        }

        book.setLoan(loan);

        addBook(book);
    }
    public void renewBook(Book book, LocalDate dueDate)
            throws LibraryException {

        if (!book.isOnLoan()
                || book.getLoan().getPatron() != this) {

            throw new LibraryException(
                    "The book is not on loan to this patron.");
        }

        book.setDueDate(dueDate);
    }

    public void returnBook(Book book)
            throws LibraryException {

        if (!book.isOnLoan()
                || book.getLoan().getPatron() != this) {

            throw new LibraryException(
                    "The book is not on loan to this patron.");
        }

        book.getLoan().setReturned(true);

        books.remove(book);

        book.returnToLibrary();
    }
    
    public void addBook(Book book) {
        if (!books.contains(book)) {
            books.add(book);
        }
    }
}
 