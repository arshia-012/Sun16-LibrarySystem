package bcu.sun16.librarysystem.data;

import java.io.IOException;

import bcu.sun16.librarysystem.main.LibraryException;
import bcu.sun16.librarysystem.model.Library;

public class PatronDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/patrons.txt";
    
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        // TODO: implementation here
    }

    @Override
    public void storeData(Library library) throws IOException {
        // TODO: implementation here
    }
}
 