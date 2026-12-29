
package topic13.externaldata.examples;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * This class hides all the HTTP details from the rest of the program. Other
 * classes only call getRate("MYR", "USD") and receive a number, or an
 * ExchangeRateException that explains why no number is available.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class ExchangeRateClient {

    // Start of every endpoint; the two currency codes are added at the end
    private static final String BASE_URL = "https://api.frankfurter.dev/v2/rate/";

    // HTTP status code that means the request succeeded
    private static final int HTTP_OK = 200;

    // Longest time to wait for the server before giving up
    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    // The client object that sends every request of this class
    private HttpClient client;

    /**
     * Creates the exchange rate client.
     */
    public ExchangeRateClient() {
        client = HttpClient.newBuilder()
                .connectTimeout(TIMEOUT)
                .build();
    }

    /**
     * Gets the latest exchange rate from one currency to another.
     *
     * @param base  the currency to convert from, e.g. "MYR"
     * @param quote the currency to convert to, e.g. "USD"
     * @return how many units of quote equal 1 unit of base
     * @throws ExchangeRateException if the rate cannot be obtained
     */
    public double getRate(String base, String quote) throws ExchangeRateException {

        // Step 1: Build the request, e.g. GET .../v2/rate/MYR/USD
        URI address = URI.create(BASE_URL + base + "/" + quote);
        HttpRequest request = HttpRequest.newBuilder(address)
                .header("Accept", "application/json")
                .timeout(TIMEOUT)
                .GET()
                .build();

        try {
            // Step 2: Send the request and receive the body as text
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            // Step 3: Check the status code before using the body.
            // A server that answers 404 or 422 does NOT cause an exception,
            // so the program must check the code itself.
            if (response.statusCode() != HTTP_OK) {
                throw new ExchangeRateException("Server answered with status "
                        + response.statusCode() + ": " + response.body());
            }

            // Step 4: Take the value of "rate" out of the JSON body
            return extractRate(response.body());

        } catch (IOException e) {
            // Exception chaining: keep the original cause inside the new exception
            throw new ExchangeRateException("Cannot reach the exchange rate service ("
                    + e.getClass().getSimpleName() + ")", e);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ExchangeRateException("The request was interrupted.", e);
        }
    }

    /**
     * Reads the number stored under the key "rate" in a JSON text such as
     * {"date":"2026-12-15","base":"MYR","quote":"USD","rate":0.2386}.
     * Only String methods are used, so no extra library is needed.
     *
     * @param json the JSON text returned by the Web API
     * @return the value of "rate"
     * @throws ExchangeRateException if the key is missing or the value is not a number
     */
    private double extractRate(String json) throws ExchangeRateException {

        // Step 1: Find the key, then the colon that follows it
        int keyIndex = json.indexOf("\"rate\"");
        if (keyIndex == -1) {
            throw new ExchangeRateException("No rate found in the response: " + json);
        }
        int valueStart = json.indexOf(':', keyIndex) + 1;

        // Step 2: The value ends at the next comma or closing brace
        int valueEnd = valueStart;
        while (valueEnd < json.length()
                && json.charAt(valueEnd) != ','
                && json.charAt(valueEnd) != '}') {
            valueEnd++;
        }

        // Step 3: Convert the text of the value into a double
        String valueText = json.substring(valueStart, valueEnd).trim();
        try {
            return Double.parseDouble(valueText);
        } catch (NumberFormatException e) {
            throw new ExchangeRateException("The rate is not a number: " + valueText, e);
        }
    }
}
