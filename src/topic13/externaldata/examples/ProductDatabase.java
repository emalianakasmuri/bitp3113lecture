
package topic13.externaldata.examples;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * This class is the only class that contains SQL for the product table. Other
 * classes, such as the console demo and the GUI, work with Product objects
 * and call the methods of this class instead of writing SQL themselves.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class ProductDatabase {

    // SQL to read every product, in order of product number
    private static final String SELECT_ALL =
            "SELECT product_no, name, price FROM product ORDER BY product_no";

    // SQL to read one product; ? is a placeholder filled in later
    private static final String SELECT_BY_NO =
            "SELECT product_no, name, price FROM product WHERE product_no = ?";

    // SQL to add one product
    private static final String INSERT =
            "INSERT INTO product (product_no, name, price) VALUES (?, ?, ?)";

    // SQL to change the price of one product
    private static final String UPDATE_PRICE =
            "UPDATE product SET price = ? WHERE product_no = ?";

    // SQL to remove one product
    private static final String DELETE =
            "DELETE FROM product WHERE product_no = ?";

    /**
     * Reads every product from the product table.
     *
     * @return a list of all products, ordered by product number
     * @throws SQLException if the database cannot be read
     */
    public ArrayList<Product> findAll() throws SQLException {

        ArrayList<Product> products = new ArrayList<>();

        // All three resources are closed automatically, in reverse order:
        // ResultSet first, then PreparedStatement, then Connection
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
             ResultSet rows = statement.executeQuery()) {

            // next() moves to the next row; it returns false after the last row
            while (rows.next()) {
                products.add(toProduct(rows));
            }
        }
        return products;
    }

    /**
     * Reads one product by its number.
     *
     * @param productNo the number of the product to find
     * @return the product, or null if no product has that number
     * @throws SQLException if the database cannot be read
     */
    public Product findByNo(int productNo) throws SQLException {

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BY_NO)) {

            // Fill placeholder number 1 (the first ?) with the product number
            statement.setInt(1, productNo);

            try (ResultSet rows = statement.executeQuery()) {
                // At most one row can match, because product_no is the primary key
                if (rows.next()) {
                    return toProduct(rows);
                }
                return null;
            }
        }
    }

    /**
     * Adds a new product to the product table.
     *
     * @param product the product to add
     * @return the number of rows added (1 when successful)
     * @throws SQLException if the product cannot be added, e.g. the product
     *                      number is already used
     */
    public int insert(Product product) throws SQLException {

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT)) {

            // The placeholders are numbered from 1, from left to right
            statement.setInt(1, product.getProductNo());
            statement.setString(2, product.getName());
            statement.setDouble(3, product.getPrice());

            // executeUpdate() is used for INSERT, UPDATE and DELETE
            return statement.executeUpdate();
        }
    }

    /**
     * Changes the price of a product.
     *
     * @param productNo the number of the product to change
     * @param newPrice  the new unit price in RM
     * @return the number of rows changed (0 if no product has that number)
     * @throws SQLException if the database cannot be changed
     */
    public int updatePrice(int productNo, double newPrice) throws SQLException {

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_PRICE)) {

            statement.setDouble(1, newPrice);
            statement.setInt(2, productNo);
            return statement.executeUpdate();
        }
    }

    /**
     * Removes a product from the product table.
     *
     * @param productNo the number of the product to remove
     * @return the number of rows removed (0 if no product has that number)
     * @throws SQLException if the database cannot be changed
     */
    public int delete(int productNo) throws SQLException {

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE)) {

            statement.setInt(1, productNo);
            return statement.executeUpdate();
        }
    }

    /**
     * Converts the current row of a result set into a Product object.
     *
     * @param rows a result set positioned on a row
     * @return a Product holding the values of that row
     * @throws SQLException if a column cannot be read
     */
    private Product toProduct(ResultSet rows) throws SQLException {
        // Columns are read by name; the SQL type is converted to a Java type
        int productNo = rows.getInt("product_no");
        String name = rows.getString("name");
        double price = rows.getDouble("price");
        return new Product(productNo, name, price);
    }
}
