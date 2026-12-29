
package topic09.exception.examples;

/**
 * This class process marks within  a try-catch block.
 */
public class MarkEntryApp {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    		
    		// Create object to process marks
        MarkEntry entry = new MarkEntry();  
        try {
        	
        		// Invoking method with valid mark
            entry.recordMark(85); 
            
            // Invoking method with invalid mark and it will throws 
            // InvalidMarkException
            entry.recordMark(105); 
            
        } catch (InvalidMarkException e) {
            
        		// Catching and processing customized exception
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
