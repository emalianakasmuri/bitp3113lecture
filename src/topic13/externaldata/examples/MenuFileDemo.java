
package topic13.externaldata.examples;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * This class is the driver for MenuFileReader and SalesReportWriter. It shows
 * reading from one text file and writing to another text file.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class MenuFileDemo {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        Path menuFile = Path.of("data", "menu.csv");
        Path reportFile = Path.of("data", "sales-report.txt");

        MenuFileReader menuReader = new MenuFileReader();
        SalesReportWriter reportWriter = new SalesReportWriter();

        try {
            // Step 1: Read the menu from the CSV file
            ArrayList<Product> menu = menuReader.readMenu(menuFile);
            System.out.println("Products read from " + menuFile + ": " + menu.size());
            for (Product product : menu) {
                System.out.println("  " + product);
            }

            // Step 2: Create an order using products from the menu
            ArrayList<OrderedProduct> order = new ArrayList<>();
            order.add(new OrderedProduct(menu.get(0), 2));   // 2 x Big Mac
            order.add(new OrderedProduct(menu.get(2), 2));   // 2 x French Fries
            order.add(new OrderedProduct(menu.get(3), 2));   // 2 x Coca-Cola

            // Step 3: Write the sales report into a text file
            double total = reportWriter.writeReport(reportFile, order);
            System.out.println();
            System.out.printf("Sales report saved to %s (total RM %.2f)%n",
                    reportFile.toAbsolutePath(), total);

        } catch (IOException e) {
        	
            // Any problem with either file is reported here
            System.out.println("File error: " + e.getMessage());
        }
    }
}
