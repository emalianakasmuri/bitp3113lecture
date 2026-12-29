
package topic09.exception.examples;

/**
 * This class demonstrating exception handling for a method that is expected to
 * throw an exception
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class ClaimThrowCatchDemo {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
    		// Create object
    		CircleCalculator calculator = new CircleCalculator();
    	
    	
        try {
        		
        		// Invoke method with valid radius, should not throw an exception
        		double area = calculator.circleArea(2.0);
            System.out.printf("Area = %.2f%n", area);
            
            // Invoke method with an invalid radius, should throw an exception,
            // so program control jumps to catch
            area = calculator.circleArea(-1.0);
            System.out.printf("Area = %.2f%n", area);
            
            System.out.println("This line is skipped");
            
        } catch (Exception e) { // 3. Catch
        	
            System.out.println("Caught: " + e.getMessage());
            
        }
    }
}
