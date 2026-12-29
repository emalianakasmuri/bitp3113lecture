
package topic13.externaldata.examples;

/**
 * This class is the driver class for ProductManagerFrame. It creates the data
 * layer object, passes it to the GUI and shows the window.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class ProductManagerApp {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // Data layer: the only object that talks to MySQL
        ProductDatabase productDatabase = new ProductDatabase();

        // GUI layer: receives the data layer object through its constructor
        ProductManagerFrame window = new ProductManagerFrame(productDatabase);

        // Make the window appear on screen
        window.setVisible(true);
    }
}
