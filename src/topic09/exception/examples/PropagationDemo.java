package topic09.exception.examples;

/**
 * This class is used for exception propagation demo.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class PropagationDemo {

   
    /**
     * This method throws an unchecked exception that it does not handle.
     *
     * @param value a number that must not be negative
     * @throws IllegalArgumentException if value is negative
     */
    public void methodB(int value) {
    	
        System.out.println("methodB starts");
        
        if (value < 0) {
        	
            // No catch here, so the exception leaves methodB immediately
            throw new IllegalArgumentException("value is negative");
        }
        
        System.out.println("methodB ends");
    }

    /**
     * This method calls methodB and does not handle the exception either.
     *
     * @param value the number passed on to methodB
     * @throws IllegalArgumentException if value is negative 
     * (passed on from methodB)
     */
    public void methodA(int value) {
    	
        System.out.println("methodA starts");
        
        // Exception passes through methodA
        methodB(value);   
        
        // skipped when methodB throws
        System.out.println("methodA ends");   
    }
}
