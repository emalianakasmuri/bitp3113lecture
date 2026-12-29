
package topic09.exception.examples;

/**
 * This class performs integer division.  Any exception it causes is left 
 * for the caller to handle.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class Divider {

    /**
     * This method divides one whole number by another.
     *
     * @param a the dividend
     * @param b the divisor
     * @return the result of a / b (whole-number division)
     * @throws ArithmeticException if b is zero
     */
    public int divide(int a, int b) {
    	
        // Integer division by zero throws ArithmeticException
        return a / b;
    }
}
