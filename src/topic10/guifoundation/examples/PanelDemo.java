package topic10.guifoundation.examples;


/**
 * This class is the driver class for ContactFrame.  Upon screen lauching, some 
 * information about the window is displayed on the console.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */

public class PanelDemo {
	
	/**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
    	// Create instance of ContactFramee
        ContactFrame window = new ContactFrame();
        
        // Make the window appear on screen
        window.setVisible(true);
        
        // Fetch some information about the frame
        System.out.println("Form panel components: " + window.getFormComponentCount());
        System.out.println("Button panel components: " + window.getButtonComponentCount());
    }

}
