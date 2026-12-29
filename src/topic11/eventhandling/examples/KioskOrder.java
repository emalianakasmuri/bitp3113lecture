
package topic11.eventhandling.examples;

import java.util.ArrayList;

/**
 * The order that a customer builds at the kiosk.
 * It knows nothing about buttons or windows; it only keeps the data,
 * so the same class can be used by a console program or a GUI.
 */
public class KioskOrder {

    /** Order lines added by the customer, in the order they were added. */
    private ArrayList<OrderedProduct> orderedProducts = new ArrayList<>();

    /** true if the order is takeaway, false if it is dine-in. */
    private boolean takeaway;

    /**
     * Adds one order line.
     *
     * @param product  the product chosen
     * @param quantity the number of units
     */
    public void addProduct(Product product, int quantity) {
        orderedProducts.add(new OrderedProduct(product, quantity));
    }

    /**
     * Removes all order lines and sets the order back to dine-in.
     */
    public void clear() {
        orderedProducts.clear();
        takeaway = false;
    }

    /**
     * Calculates the total of all order lines.
     *
     * @return the order total in RM
     */
    public double getTotal() {
        double total = 0.0;
        for (OrderedProduct line : orderedProducts) {
            total += line.getSubtotal();
        }
        return total;
    }

    /**
     * Returns the order lines.
     *
     * @return the list of order lines
     */
    public ArrayList<OrderedProduct> getOrderedProducts() {
        return orderedProducts;
    }

    /**
     * Checks whether the order has no lines.
     *
     * @return true if nothing has been ordered
     */
    public boolean isEmpty() {
        return orderedProducts.isEmpty();
    }

    /**
     * Returns whether the order is takeaway.
     *
     * @return true for takeaway, false for dine-in
     */
    public boolean isTakeaway() {
        return takeaway;
    }

    /**
     * Sets the order type.
     *
     * @param takeaway true for takeaway, false for dine-in
     */
    public void setTakeaway(boolean takeaway) {
        this.takeaway = takeaway;
    }
}
