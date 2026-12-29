
package topic13.externaldata.examples;

import java.sql.SQLException;
import java.util.ArrayList;

/**
 * This class is the driver for ProductDatabase. It runs the four basic
 * database operations (create, read, update and delete) on the product
 * table. The new product is removed at the end, so the program can be run
 * again with the same result.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class ProductDatabaseDemo {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        ProductDatabase productDatabase = new ProductDatabase();

        try {
        	
            // Step 1: READ - display the menu stored in the database
            showMenu("Menu in the database:", productDatabase.findAll());

            // Step 2: CREATE - add a new product
            Product promo = new Product(106, "Spicy McDeluxe", 17.50);
            int added = productDatabase.insert(promo);
            System.out.println("Rows added   : " + added);

            // Step 3: UPDATE - change the price of the new product
            int changed = productDatabase.updatePrice(106, 18.90);
            System.out.println("Rows changed : " + changed);

            // Step 4: READ one product to confirm the change
            Product found = productDatabase.findByNo(106);
            System.out.println("Product 106  : " + found);

            // Step 5: DELETE - remove the new product again
            int removed = productDatabase.delete(106);
            System.out.println("Rows removed : " + removed);

            // Step 6: READ a product that no longer exists
            System.out.println("Product 106  : " + productDatabase.findByNo(106));

        } catch (SQLException e) {
        	
            // Every database problem arrives here as an SQLException
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /**
     * Displays a title followed by every product in a list.
     *
     * @param title    the text shown above the list
     * @param products the products to display
     */
    private static void showMenu(String title, ArrayList<Product> products) {
    	
        System.out.println(title);
        
        for (Product product : products) {
        	
            System.out.println("  " + product);
        }
        
        System.out.println();
    }
}
