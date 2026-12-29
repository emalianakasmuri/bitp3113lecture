
package topic11.eventhandling.examples;

/**
 * One line of an order, such as "2 x Big Mac".
 */
public class OrderedProduct {

    /** The product that was ordered. */
    private Product product;

    /** Number of units ordered (1 or more). */
    private int quantity;

    /**
     * Creates an order line.
     *
     * @param product  the product that was ordered
     * @param quantity the number of units ordered
     */
    public OrderedProduct(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    /**
     * Returns the product of this line.
     *
     * @return the ordered product
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Returns the quantity of this line.
     *
     * @return the number of units
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Calculates the amount for this line.
     *
     * @return price x quantity, in RM
     */
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    /**
     * Returns one formatted line for the order list.
     *
     * @return for example " 2 x Big Mac             RM  33.80"
     */
    @Override
    public String toString() {
        return String.format("%2d x %-18s RM %6.2f", quantity, product.getName(), getSubtotal());
    }
}
