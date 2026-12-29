
package topic13.externaldata.examples;

/**
 * This class represents a product on the McDonald's menu. The same class is
 * used in Topic 08. In this topic, Product objects are created from data that
 * comes from an external data source: a CSV file, a MySQL table or a form.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class Product {

    // Unique number that identifies the product, e.g. 101
    private int productNo;

    // Name of the product shown on the menu, e.g. "Big Mac"
    private String name;

    // Unit price of the product in RM
    private double price;

    /**
     * Creates a product with its number, name and price.
     *
     * @param productNo unique product number
     * @param name      product name
     * @param price     unit price in RM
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
     * Changes the product number.
     *
     * @param productNo the new product number
     */
    public void setProductNo(int productNo) {
        this.productNo = productNo;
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
     * Changes the product name.
     *
     * @param name the new product name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the unit price.
     *
     * @return the unit price in RM
     */
    public double getPrice() {
        return price;
    }

    /**
     * Changes the unit price.
     *
     * @param price the new unit price in RM
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Returns one line of text that describes the product. Overriding
     * toString() (Topic 07) lets the product be printed directly.
     *
     * @return the product as text, e.g. "101  Big Mac   RM 16.90"
     */
    @Override
    public String toString() {
        // %-4d, %-18s and %6.2f line the columns up neatly
        return String.format("%-4d %-18s RM %6.2f", productNo, name, price);
    }
}
