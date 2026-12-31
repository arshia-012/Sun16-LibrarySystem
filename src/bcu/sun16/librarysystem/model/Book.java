package bcu.sun16.librarysystem.model;

import java.time.LocalDate;

import bcu.sun16.librarysystem.main.LibraryException;

public class Book {
    
    private int id;
    private String title;
    private String author;
    private String publicationYear;
    private String publisher;
    private boolean deleted;

    private Loan loan;
    
    
    public Book(int id, String title, String author, String publicationYear) {
    	this(id, title, author, publicationYear, "Unknown");
    }

    public Book(int id, String title, String author, String publicationYear, String publisher) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.publisher = publisher;
    }

    public int getId() {
        return id;
    } 

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
     
    public String getPublisher() {
    	return publisher;
    }
    
    public void setPublisher(String publisher) {
    	this.publisher = publisher;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }
    
    public boolean isDeleted() {
    	return deleted;
    }
    
    public void setDeleted(boolean deleted) {
    	this.deleted = deleted;
    }
	
    public String getDetailsShort() {
        return "Book #" + id + " - " + title;
    }

    public String getDetailsLong() {
    	return "Book ID: " + id + "\nTitle: " + title
        		+ "\nAuthor: " + author + "\nPublication Year: " 
        		+ publicationYear + "\nPublisher: " + publisher
        		+ "\nStatus: " + getStatus(); 
    }
    
    public boolean isOnLoan() {
        return (loan != null);
    }
    
    public String getStatus() {
    	if (isOnLoan()) {
    		return "This Book is on loan.";
    	} else {
    		return "This Book is available";
    	}
    }

    public LocalDate getDueDate() {
    	 if (loan != null) {
         	return loan.getDueDate();
         } else {
         	return null;
         }
    }
    
    public void setDueDate(LocalDate dueDate) throws LibraryException {
    	if (loan != null) {
        	loan.setDueDate(dueDate);
        } else {
        	throw new LibraryException("Book is not currently on loan.");
        }
    }

    public Loan getLoan() {
        return loan;
    }

    public void setLoan(Loan loan) {
        this.loan = loan;
    }

    public void returnToLibrary() {
        loan = null;
    }
}
