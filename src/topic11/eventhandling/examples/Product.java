
package topic11.eventhandling.examples;

/**
 * A product that a customer can order, such as a Big Mac or a Coca-Cola.
 * The class is the same Product class used since Topic 04.
 */
public class Product {

    /** Product number that identifies the product on the menu, e.g. 101. */
    private int productNo;

    /** Name of the product shown to the customer, e.g. "Big Mac". */
    private String name;

    /** Selling price of one unit of the product, in RM. */
    private double price;

    /**
     * Creates a product with its number, name and price.
     *
     * @param productNo the product number, e.g. 101
     * @param name      the product name, e.g. "Big Mac"
     * @param price     the price of one unit in RM
     */
    public Product(int productNo, String name, double price) {
        this.productNo = productNo;
        this.name = name;
        this.price = price;
    }

    /**
     * Returns the product number.
     *
     * @return the product number
     */
    public int getProductNo() {
        return productNo;
    }

    /**
     * Returns the product name.
     *
     * @return the product name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the price of one unit.
     *
     * @return the price in RM
     */
    public double getPrice() {
        return price;
    }

    /**
     * Returns the text shown for this product inside a combo box.
     * JComboBox calls toString() to decide what to display.
     *
     * @return the product name and price, e.g. "Big Mac (RM 16.90)"
     */
    @Override
    public String toString() {
        return String.format("%s (RM %.2f)", name, price);
    }
}
