package topic09.exception.examples;

/**
 * This class simulates opening and closing a connection around a risky division.
 * The try-catch-finally block is here, in the class with main.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class DividerDemo {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
    		// Object creation
        Divider divider = new Divider();  
        int dividend = 8;                 
        int[] divisors = {2, 0};          

        for (int divisor : divisors) {
        	
            System.out.println("Open connection");
            
            try {
                // Risky statement: divide() throws ArithmeticException when 
            		// divisor is 0
                int result = divider.divide(dividend, divisor);
                System.out.println(dividend + " / " + divisor + " = " + result);
            
            } catch (ArithmeticException e) {
            	
                // Runs only when the division fails
                System.out.println("Error: " + e.getMessage());
                
            } finally {
            	
                // Clean-up code: runs in BOTH cases, so the connection is 
            		// never left open
                System.out.println("Close connection");
            }
        }
    }
}
