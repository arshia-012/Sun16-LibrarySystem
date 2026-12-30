package bcu.cmp5332.librarysystem.model;

import bcu.cmp5332.librarysystem.main.LibraryException;
import java.util.*;

public class Library {
    
    private final int loanPeriod = 7;
    private final Map<Integer, Patron> patrons = new TreeMap<>();
    private final Map<Integer, Book> books = new TreeMap<>();

    public int getLoanPeriod() {
        return loanPeriod;
    }

    public List<Book> getBooks() {
        List<Book> out = new ArrayList<>(books.values());
        return Collections.unmodifiableList(out);
    }

    public Book getBookByID(int id) throws LibraryException {
        if (!books.containsKey(id)) {
            throw new LibraryException("There is no such book with that ID.");
        }
        return books.get(id);
    }

    // ===== Harshil: patron methods =====

    /**
     * @return every patron, including soft-deleted ones (needed for saving)
     */
    public List<Patron> getPatrons() {
        List<Patron> out = new ArrayList<>(patrons.values());
        return Collections.unmodifiableList(out);
    }

    /**
     * @return only the patrons who have not been soft deleted
     */
    public List<Patron> getActivePatrons() {
        List<Patron> out = new ArrayList<>();
        for (Patron patron : patrons.values()) {
            if (!patron.isDeleted()) {
                out.add(patron);
            }
        }
        return Collections.unmodifiableList(out);
    }

    /**
     * Finds a patron by ID (deleted patrons are also returned).
     *
     * @param id the patron ID
     * @return the patron
     * @throws LibraryException if there is no patron with that ID
     */
    public Patron getPatronByID(int id) throws LibraryException {
        if (!patrons.containsKey(id)) {
            throw new LibraryException("There is no such patron with that ID.");
        }
        return patrons.get(id);
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Duplicate book ID.");
        }
        books.put(book.getId(), book);
    }

    /**
     * Adds a patron to the library.
     *
     * @param patron the patron to add
     * @throws IllegalArgumentException if a patron with the same ID exists
     */
    public void addPatron(Patron patron) {
        if (patrons.containsKey(patron.getId())) {
            throw new IllegalArgumentException("Duplicate patron ID.");
        }
        patrons.put(patron.getId(), patron);
    }
}
