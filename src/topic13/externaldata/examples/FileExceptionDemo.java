
package topic13.externaldata.examples;

import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * This class reads two menu files. The first file does not exist, so a
 * NoSuchFileException is caught. The second file exists but has two bad
 * lines, which are skipped while the good lines are still loaded.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class FileExceptionDemo {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        MenuFileReader menuReader = new MenuFileReader();

        // Case 1: the file does not exist
        System.out.println("Case 1: Reading data/menu-2025.csv");
        loadMenu(menuReader, Path.of("data", "menu-2025.csv"));

        // Case 2: the file exists but two lines have wrong data
        System.out.println("Case 2: Reading data/menu-with-error.csv");
        loadMenu(menuReader, Path.of("data", "menu-with-error.csv"));
    }

    /**
     * Reads a menu file and reports the result or the error.
     *
     * @param menuReader the object that reads the menu file
     * @param menuFile   the path of the menu file
     */
    private static void loadMenu(MenuFileReader menuReader, Path menuFile) {

        try {
        	
            ArrayList<Product> menu = menuReader.readMenu(menuFile);
            System.out.println("Products loaded: " + menu.size());

        } catch (NoSuchFileException e) {
        	
            // The more specific exception is caught first (Topic 12).
            // getMessage() returns the name of the missing file.
            System.out.println("Menu file not found: " + e.getMessage());

        } catch (IOException e) {
        	
            // Any other input/output problem, e.g. no permission to read
            System.out.println("Cannot read the menu file: " + e.getMessage());

        } finally {
        	
            // Runs in every case; the file itself was already closed
            // by try-with-resources inside readMenu()
            System.out.println("Finished with " + menuFile.getFileName());
            System.out.println();
        }
    }
}
