package bcu.sun16.librarysystem.commands;

import bcu.sun16.librarysystem.model.Library;

import java.time.LocalDate;

public class Help implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) {
        System.out.println(Command.HELP_MESSAGE);
    }
}
 