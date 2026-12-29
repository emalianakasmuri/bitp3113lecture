
package topic13.externaldata.examples;

/**
 * This class represents one line in a customer order, for example
 * "2 x Big Mac". It is the same class used in Topic 08. In this topic its
 * data is written to a sales report file and converted to another currency.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class OrderedProduct {

    // The product that the customer ordered (association with Product)
    private Product orderedProduct;

    // Number of units ordered
    private int quantity;

    // Price of this line in RM (unit price x quantity)
    private double subTotal;

    /**
     * Creates an order line and calculates its subtotal.
     *
     * @param orderedProduct the product ordered
     * @param quantity       the number of units ordered
     */
    public OrderedProduct(Product orderedProduct, int quantity) {
        this.orderedProduct = orderedProduct;
        this.quantity = quantity;

        // The subtotal is calculated once, when the line is created
        this.subTotal = calculateSubTotal();
    }

    /**
     * Calculates the subtotal of this line.
     *
     * @return unit price x quantity, in RM
     */
    public double calculateSubTotal() {
        return orderedProduct.getPrice() * quantity;
    }

    /**
     * Returns the product of this line.
     *
     * @return the ordered product
     */
    public Product getOrderedProduct() {
        return orderedProduct;
    }

    /**
     * Returns the quantity of this line.
     *
     * @return the number of units ordered
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Returns the subtotal of this line.
     *
     * @return the subtotal in RM
     */
    public double getSubTotal() {
        return subTotal;
    }
}
