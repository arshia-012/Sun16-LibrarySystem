package bcu.sun16.librarysystem.gui;

import bcu.sun16.librarysystem.commands.BorrowBook;
import bcu.sun16.librarysystem.commands.ReturnBook;
import bcu.sun16.librarysystem.commands.RenewBook;
import bcu.sun16.librarysystem.commands.Command;

import bcu.sun16.librarysystem.main.LibraryException;
import bcu.sun16.librarysystem.model.Book;
import bcu.sun16.librarysystem.model.Patron;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import javax.swing.JOptionPane;
import javax.swing.JTable;

public class LoanDialogs {

    

    public static void attachBookPopup(MainWindow window,
            JTable table, List<Book> books) {

        table.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent event) {

                int row = table.rowAtPoint(event.getPoint());

                if (row < 0) {
                    return;
                }

                Book book = books.get(
                        table.convertRowIndexToModel(row));

                if (!book.isOnLoan()) {
                    return;
                }

                Patron patron = book.getLoan().getPatron();

                String details =
                        "Patron ID: " + patron.getId()
                        + "\nName: " + patron.getName()
                        + "\nPhone: " + patron.getPhone()
                        + "\nEmail: " + patron.getEmail()
                        + "\nDue date: " + book.getDueDate();

                JOptionPane.showMessageDialog(window,
                        details, "Borrower details",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    

    public static void attachPatronPopup(MainWindow window,
            JTable table, List<Patron> patrons) {

        table.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent event) {

                int row = table.rowAtPoint(event.getPoint());

                if (row < 0) {
                    return;
                }

                Patron patron = patrons.get(
                        table.convertRowIndexToModel(row));

                if (patron.getBooks().isEmpty()) {
                    return;
                }

                StringBuilder details = new StringBuilder();

                for (Book book : patron.getBooks()) {

                    details.append(book.getDetailsShort())
                           .append("\nAuthor: ")
                           .append(book.getAuthor())
                           .append("\nPublication year: ")
                           .append(book.getPublicationYear())
                           .append("\nPublisher: ")
                           .append(book.getPublisher())
                           .append("\nDue date: ")
                           .append(book.getDueDate())
                           .append("\n\n");
                }

                JOptionPane.showMessageDialog(window,
                        details.toString(),
                        "Books borrowed by " + patron.getName(),
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    

    private static <T> T choose(MainWindow window,
            String prompt, List<T> items,
            Function<T, String> label) {

        if (items.isEmpty()) {

            JOptionPane.showMessageDialog(window,
                    "No records available.");

            return null;
        }

        List<String> options = new ArrayList<>();

        for (T item : items) {

            options.add(label.apply(item));
        }

        Object selected = JOptionPane.showInputDialog(
                window, prompt, "Library loans",
                JOptionPane.QUESTION_MESSAGE,
                null, options.toArray(), options.get(0));

        if (selected == null) {
            return null;
        }

        return items.get(options.indexOf(selected));
    }

    

    private static List<Book> booksWithStatus(
            MainWindow window, boolean onLoan) {

        List<Book> result = new ArrayList<>();

        for (Book book : window.getLibrary().getActiveBooks()) {

            if (book.isOnLoan() == onLoan) {

                result.add(book);
            }
        }

        return result;
    }

    

    private static boolean runCommand(MainWindow window,
            Command command, LocalDate today) {

        try {

            command.execute(window.getLibrary(), today);

            return true;

        } catch (LibraryException ex) {

            JOptionPane.showMessageDialog(window,
                    ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);

            return false;
        }
    }

    

    public static void issue(MainWindow window) {

        Book book = choose(window,
                "Choose an available book",
                booksWithStatus(window, false),
                Book::getDetailsShort);

        if (book == null) {
            return;
        }

        Patron patron = choose(window,
                "Choose a patron",
                window.getLibrary().getActivePatrons(),
                p -> p.getId() + " - " + p.getName());

        if (patron == null) {
            return;
        }

        if (runCommand(window,
                new BorrowBook(patron.getId(), book.getId()),
                LocalDate.now())) {

            window.displayBooks();

            JOptionPane.showMessageDialog(window,
                    "Book borrowed. Due date: "
                    + book.getDueDate());
        }
    }

    // Requirement 8.3: Return book

    public static void returnBook(MainWindow window) {

        Book book = choose(window,
                "Choose a book to return",
                booksWithStatus(window, true),
                b -> b.getDetailsShort() + " - "
                + b.getLoan().getPatron().getName());

        if (book == null) {
            return;
        }

        int patronId = book.getLoan().getPatron().getId();

        LocalDate dueDate = book.getDueDate();

        LocalDate today = LocalDate.now();

        if (runCommand(window,
                new ReturnBook(patronId, book.getId()),
                today)) {

            String message = "Book returned.";

            if (today.isAfter(dueDate)) {

                long days = ChronoUnit.DAYS.between(
                        dueDate, today);

                message += "\nOverdue by "
                        + days + " day(s).";
            }

            window.displayBooks();

            JOptionPane.showMessageDialog(window, message);
        }
    }

    // Requirement 8.4: Renew book

    public static void renew(MainWindow window) {

        Book book = choose(window,
                "Choose a book to renew",
                booksWithStatus(window, true),
                b -> b.getDetailsShort() + " - "
                + b.getLoan().getPatron().getName());

        if (book == null) {
            return;
        }

        int patronId = book.getLoan().getPatron().getId();

        if (runCommand(window,
                new RenewBook(patronId, book.getId()),
                LocalDate.now())) {

            window.displayBooks();

            JOptionPane.showMessageDialog(window,
                    "Loan renewed. New due date: "
                    + book.getDueDate());
        }
    }
}