
package topic13.externaldata.examples;

/**
 * This exception is thrown by ExchangeRateClient when an exchange rate cannot
 * be obtained: the server cannot be reached, it returns an error status code,
 * or its answer cannot be understood. It extends Exception, so it is a
 * checked exception (Topic 12) that callers must handle.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class ExchangeRateException extends Exception {

    // Version number required by Serializable classes; removes the Eclipse warning
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message.
     *
     * @param message the description of the problem
     */
    public ExchangeRateException(String message) {
        super(message);
    }

    /**
     * Creates the exception with a message and the original exception.
     * Keeping the cause helps a programmer find the real problem later.
     *
     * @param message the description of the problem
     * @param cause   the exception that caused this problem
     */
    public ExchangeRateException(String message, Throwable cause) {
        super(message, cause);
    }
}
