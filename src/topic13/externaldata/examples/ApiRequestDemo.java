
package topic13.externaldata.examples;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * This class asks the Frankfurter Web API for the exchange rate from Malaysian
 * ringgit (MYR) to US dollar (USD) and prints the raw response.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class ApiRequestDemo {

    // Endpoint of the Web API: the rate for one pair of currencies
    private static final String ENDPOINT = "https://api.frankfurter.dev/v2/rate/MYR/USD";

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // Step 1: Create the client. One client can send many requests.
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        // Step 2: Build the request: address, method (GET) and a header
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(ENDPOINT))
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        try {
        	
            // Step 3: Send the request and wait for the response.
            // BodyHandlers.ofString() keeps the body as a String.
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            // Step 4: Display the parts of the response
            System.out.println("Request      : GET " + request.uri());
            System.out.println("Status code  : " + response.statusCode());
            System.out.println("Content type : "
                    + response.headers().firstValue("Content-Type").orElse("unknown"));
            System.out.println("Body         : " + response.body());

        } catch (IOException e) {
        	
            // No network, unknown host, timeout, or the connection was cut
            System.out.println("Network error: " + e.getMessage());

        } catch (InterruptedException e) {
        	
            // The waiting thread was stopped; restore the interrupt flag
            Thread.currentThread().interrupt();
            System.out.println("Request interrupted.");
        }
    }
}
