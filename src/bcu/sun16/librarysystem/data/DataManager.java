package bcu.sun16.librarysystem.data;

import java.io.IOException;

import bcu.sun16.librarysystem.main.LibraryException;
import bcu.sun16.librarysystem.model.Library;

public interface DataManager {
    
    public static final String SEPARATOR = "::";
    
    public void loadData(Library library) throws IOException, LibraryException;
    public void storeData(Library library) throws IOException;
}
 