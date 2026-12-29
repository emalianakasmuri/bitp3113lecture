
package topic13.externaldata.examples;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * This class reads a menu file in CSV (comma-separated values) format.
 * The first line of the file is a header. Every other line holds one
 * product in the form productNo,name,price, for example 101,Big Mac,16.90.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class MenuFileReader {

    // Character that separates the fields on one line of the CSV file
    private static final String DELIMITER = ",";

    // Number of fields expected on every product line
    private static final int FIELD_COUNT = 3;

    /**
     * Reads all products from a menu file. A line with wrong data is skipped
     * and reported, so one bad line does not stop the whole menu from loading.
     *
     * @param menuFile the path of the CSV menu file
     * @return a list of the products read from the file
     * @throws IOException if the file cannot be found, opened or read
     */
    public ArrayList<Product> readMenu(Path menuFile) throws IOException {

        // The list grows as products are read (ArrayList, Topic 08)
        ArrayList<Product> menu = new ArrayList<>();

        // try-with-resources: the reader is closed automatically at the end
        // of the block, even when an exception happens (see 13.1.3)
        try (BufferedReader reader = Files.newBufferedReader(menuFile)) {

            // Step 1: Read and ignore the header line
            String line = reader.readLine();
            int lineNumber = 1;

            // Step 2: Read the next line until readLine() returns null,
            // which means the end of the file has been reached
            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // Step 3: Skip empty lines
                if (line.isBlank()) {
                    continue;
                }

                // Step 4: Convert the line into a Product object
                Product product = parseLine(line, lineNumber);
                if (product != null) {
                    menu.add(product);
                }
            }
        }
        
        return menu;
    }

    /**
     * Converts one line of text into a Product object.
     *
     * @param line       one line from the file, e.g. "101,Big Mac,16.90"
     * @param lineNumber the position of the line in the file
     * @return the product, or null when the line has wrong data
     */
    private Product parseLine(String line, int lineNumber) {

        // split() cuts the line at every comma into an array of fields
        String[] fields = line.split(DELIMITER);

        if (fields.length != FIELD_COUNT) {
            System.out.println("Skipped line " + lineNumber
                    + " (expected " + FIELD_COUNT + " fields): " + line);
            return null;
        }

        // Text from a file is always a String, so numbers must be converted.
        // parseInt() and parseDouble() throw NumberFormatException for bad text.
        try {
            int productNo = Integer.parseInt(fields[0].trim());
            String name = fields[1].trim();
            double price = Double.parseDouble(fields[2].trim());
            return new Product(productNo, name, price);
        } catch (NumberFormatException e) {
            System.out.println("Skipped line " + lineNumber
                    + " (invalid number): " + line);
            return null;
        }
    }
}
