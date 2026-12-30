package bcu.cmp5332.librarysystem.commands;

import bcu.cmp5332.librarysystem.main.LibraryException;
import bcu.cmp5332.librarysystem.model.Library;
import bcu.cmp5332.librarysystem.model.Patron;

import java.time.LocalDate;

/**
 * Command that adds a new patron to the library.
 */
public class AddPatron implements Command {

    private final String name;
    private final String phone;
    private final String email;

    /**
     * Original constructor (kept). The email is left empty.
     */
    public AddPatron(String name, String phone) {
        this(name, phone, "");
    }

    public AddPatron(String name, String phone, String email) {
        this.name = name == null ? "" : name.trim();
        this.phone = phone == null ? "" : phone.trim();
        this.email = email == null ? "" : email.trim();
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        if (name.isEmpty()) {
            throw new LibraryException("Patron name cannot be empty.");
        }
        if (phone.isEmpty()) {
            throw new LibraryException("Patron phone number cannot be empty.");
        }
        if (!email.isEmpty() && !email.contains("@")) {
            throw new LibraryException("Email address is not valid.");
        }
        // "::" is the file separator, so it must not appear in the data
        if (name.contains("::") || phone.contains("::") || email.contains("::")) {
            throw new LibraryException("Fields cannot contain '::'.");
        }

        // getPatrons() includes deleted patrons, so IDs are never reused
        int maxId = 0;
        for (Patron p : library.getPatrons()) {
            if (p.getId() > maxId) {
                maxId = p.getId();
            }
        }
        Patron patron = new Patron(maxId + 1, name, phone, email);
        library.addPatron(patron);
        System.out.println("Patron #" + patron.getId() + " added.");
    }
}
