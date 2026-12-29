
package topic13.externaldata.examples;

import java.util.ArrayList;

/**
 * This class is the driver for ExchangeRateClient. It converts one order total
 * into three currencies. The last currency code (XYZ) does not exist, to show
 * how an error answer from the Web API is handled.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class PriceConverterDemo {

    // Currency of the prices in the restaurant
    private static final String LOCAL_CURRENCY = "MYR";

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // Step 1: Create an order and calculate its total in RM
        ArrayList<OrderedProduct> order = new ArrayList<>();
        order.add(new OrderedProduct(new Product(101, "Big Mac", 16.90), 2));
        order.add(new OrderedProduct(new Product(103, "French Fries", 4.90), 2));

        double totalRm = 0.0;
        for (OrderedProduct line : order) {
            totalRm += line.getSubTotal();
        }
        System.out.printf("Order total: RM %.2f%n%n", totalRm);

        // Step 2: Convert the total into each foreign currency
        ExchangeRateClient rateClient = new ExchangeRateClient();
        String[] currencies = {"USD", "SGD", "XYZ"};

        for (String currency : currencies) {
            try {
                double rate = rateClient.getRate(LOCAL_CURRENCY, currency);
                System.out.printf("1 MYR = %.4f %s  ->  total = %.2f %s%n",
                        rate, currency, totalRm * rate, currency);

            } catch (ExchangeRateException e) {
                // One failed currency does not stop the other conversions
                System.out.println("Cannot convert to " + currency + ": " + e.getMessage());
            }
        }
    }
}
