package bcu.sun16.librarysystem.model;

import java.time.LocalDate;

public class Loan {
    
	private final int id;
    private Patron patron;
    private Book book;
    private LocalDate startDate;
    private LocalDate dueDate;
    private boolean returned;

    public Loan(Patron patron, Book book, LocalDate startDate, LocalDate dueDate) {
        
    	
    	this(0, patron, book, startDate, dueDate);
    }
    
    public Loan(int id, Patron patron, Book book, LocalDate startDate, 
    		LocalDate dueDate) {
    	this.id = id;
    	this.patron = patron;
    	this.book = book;
    	this.startDate = startDate;
    	this.dueDate = dueDate;
    	this.returned = false;
    	
    }
    public int getId() {
    	return id;
    }
    
    public Patron getPatron() {
    	return patron;
    }
    
    public Book getBook() {
    	return book;
    }
    
    public void setBook(Book book) {
    	this.book = book;
    }
    public LocalDate getStartDate() {
    	return startDate;
    	
    }
    public void setStartDate(LocalDate startDate) {
    	this.startDate = startDate;
    }
    public LocalDate getDueDate() {
    	return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
    	this.dueDate = dueDate;
    	
    }
    
    
    public boolean isReturned() {
    	return returned;
    	
    }
    public void setReturned(boolean returned) {
    	this.returned = returned;
    }
    public void setPatron(Patron patron) {
        this.patron = patron;
    }
}
 
