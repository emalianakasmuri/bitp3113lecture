package topic09.exception.examples;

/**
 * This class creates a PropagationDemo object and calls methodA inside a 
 * try-catch block main is the only method with a handler.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class PropagationDemoApp {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
    		// Object creation
        PropagationDemo demo = new PropagationDemo();  
        
        try {
        		
        		// Invoke method that is expected to throw an exception
            demo.methodA(-1);
            
        } catch (IllegalArgumentException e) {
        	
            // The exception has propagated up: methodB -> methodA -> main
            System.out.println("main caught: " + e.getMessage());
        }
    }
}
