
package topic10.guifoundation.examples;

/**
 * This class is the driver class that creates and shows the calculator window.
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class CalculatorApp {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
    	// Creating calculator frame
        CalculatorFrame calculator = new CalculatorFrame();
        calculator.setVisible(true);

        // Console output confirms the window was built as planned
        System.out.println("Calculator window displayed.");
        System.out.println("Keypad buttons: " + calculator.getKeyCount());
    }
}
