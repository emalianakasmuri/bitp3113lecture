
package topic13.externaldata.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * This class opens connections to the mcdonalds_db database on the local
 * MySQL server. Every other class asks this class for a connection, so the
 * URL, user name and password are written only once.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class DatabaseConnection {

    // JDBC URL: protocol jdbc:mysql, server localhost, port 3306, database mcdonalds_db
    private static final String URL = "jdbc:mysql://localhost:3306/mcdonalds_db";

    // MySQL user created by sql/mcdonalds_db.sql
    private static final String USER = "bitp3113";

    // Password of the MySQL user (kept simple for the lab only)
    private static final String PASSWORD = "oop2026";

    /**
     * Private constructor: this class only has static members, so no object
     * of it is ever needed (static keyword, Topic 06).
     */
    private DatabaseConnection() {
    }

    /**
     * Opens a new connection to the database. The caller must close the
     * connection, preferably with try-with-resources.
     *
     * @return an open connection to mcdonalds_db
     * @throws SQLException if the server cannot be reached, the database does
     *                      not exist, the login fails or no driver is found
     */
    public static Connection getConnection() throws SQLException {
    	
        // DriverManager finds the driver (MySQL Connector/J) on the build
        // path that understands the jdbc:mysql URL and asks it to connect
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
