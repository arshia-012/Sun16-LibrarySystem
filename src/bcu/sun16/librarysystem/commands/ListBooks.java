package bcu.sun16.librarysystem.commands;

import java.time.LocalDate;
import java.util.List;

import bcu.sun16.librarysystem.main.LibraryException;
import bcu.sun16.librarysystem.model.Book;
import bcu.sun16.librarysystem.model.Library;

public class ListBooks implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        List<Book> books = library.getBooks();
        for (Book book : books) {
            System.out.println(book.getDetailsShort());
        }
        System.out.println(books.size() + " book(s)");
    }
}
 