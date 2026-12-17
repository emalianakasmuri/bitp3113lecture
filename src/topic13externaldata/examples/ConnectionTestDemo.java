
package topic13externaldata.examples;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

/**
 * This class opens one connection to mcdonalds_db and displays information
 * about the database server. It is the first program to run after the
 * database and the driver have been set up.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class ConnectionTestDemo {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // try-with-resources closes the connection automatically
        try (Connection connection = DatabaseConnection.getConnection()) {

            // DatabaseMetaData describes the database the program is connected to
            DatabaseMetaData info = connection.getMetaData();

            System.out.println("Connected to the database successfully.");
            System.out.println("URL              : " + info.getURL());
            System.out.println("Database product : " + info.getDatabaseProductName());
            System.out.println("Database version : " + info.getDatabaseProductVersion());

        } catch (SQLException e) {
            
        	// The message explains what went wrong, e.g. wrong password
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}
