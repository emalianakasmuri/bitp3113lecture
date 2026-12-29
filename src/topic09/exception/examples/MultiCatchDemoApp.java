package topic09.exception.examples;

/**
 * This class class invokes methods with multiple catches.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class MultiCatchDemoApp {

  
    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
    	
    		// Aset of data with valid and invalid number
        String[] data = {"7", "seven"};
        
        // Create object
        MultiCatchDemo demo = new MultiCatchDemo();
        
        // Shall works, not throwing any exception
        demo.readNumber(data, 0); 
        
        // Shall throw NumberFormatException
        demo.readNumber(data, 1);
        
        // Shall throw ArrayIndexOutOfBoundsException
        demo.readNumber(data, 5);   
    }
}
