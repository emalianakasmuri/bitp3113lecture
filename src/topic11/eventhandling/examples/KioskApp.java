
package topic11.eventhandling.examples;

import java.util.ArrayList;

/**
 * Driver class of the self-order kiosk.
 */
public class KioskApp {

    /**
     * Builds the menu of five products (the same as data/menu.csv in Topic 13).
     *
     * @return the list of menu products
     */
    public static ArrayList<Product> createMenu() {
        ArrayList<Product> menu = new ArrayList<>();
        menu.add(new Product(101, "Big Mac", 16.90));
        menu.add(new Product(102, "McChicken", 16.90));
        menu.add(new Product(103, "French Fries", 4.90));
        menu.add(new Product(104, "Coca-Cola", 4.50));
        menu.add(new Product(105, "McFlurry Oreo", 6.50));
        return menu;
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        KioskOrder order = new KioskOrder();                   // Model
        KioskFrame view = new KioskFrame(createMenu());        // View (event sources)
        KioskController controller = new KioskController(view, order); // Controller (listener)

        // Registration: connect every event source to the listener
        view.registerController(controller);
        view.setVisible(true);
    }
}
