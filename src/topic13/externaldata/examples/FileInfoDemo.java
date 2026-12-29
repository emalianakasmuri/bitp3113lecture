package topic13.externaldata.examples;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * This class displays information about two files: the menu file that exists
 * in the data folder, and a promotion file that does not exist yet.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class FileInfoDemo {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // Step 1: Describe the location of the files with Path objects.
        // The path is relative, so Java looks for it inside the project folder.
        Path menuFile = Path.of("data", "menu.csv");
        Path promoFile = Path.of("data", "promo.csv");

        // Step 2: Display information about each file
        showFileInfo(menuFile);
        showFileInfo(promoFile);
    }

    /**
     * Displays the name, full location, existence and size of a file.
     *
     * @param file the path of the file to describe
     */
    private static void showFileInfo(Path file) {

        System.out.println("File name     : " + file.getFileName());

        // toAbsolutePath() shows the complete location on the disk
        System.out.println("Absolute path : " + file.toAbsolutePath());

        // A Path only describes a location; Files.exists() checks the disk
        boolean exists = Files.exists(file);
        System.out.println("Exists        : " + exists);

        if (exists) {
        	
            System.out.println("Readable      : " + Files.isReadable(file));

            // Files.size() reads from the disk, so it may throw IOException
            try {
            	
                System.out.println("Size          : " 
                		+ Files.size(file) + " bytes");
                
            } catch (IOException e) {
            	
                System.out.println("Size          : unknown (" 
                		+ e.getMessage() + ")");
            }
        }
        
        System.out.println();
    }
}
