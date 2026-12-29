package topic10.guifoundation.examples;


/**
 * This class is a driver for FlowLayouDemo.java
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class FlowLayoutApp {

	/**
     * Program entry point.
     * Launching a flow layout window
     *
     * @param args command-line arguments (not used)
     */
	public static void main(String[] args) {
		
		// Create the window
        FlowLayoutDemo window = new FlowLayoutDemo();
        
        // Display the window
        window.setVisible(true);
        
        
        System.out.println("FlowLayout demo displayed."); 

	}

}
