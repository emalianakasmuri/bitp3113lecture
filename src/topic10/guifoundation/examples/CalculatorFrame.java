
package topic10.guifoundation.examples;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;   

/**
 * This class represents the calculator window. It builds the screen of a simple 
 * calculator by NESTING layout managers:
 * 	- BorderLayout for the window.
 * 	- GridLayout for the keypad.
 *  - FlowLayout for the bottom bar.
 *  
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class CalculatorFrame extends JFrame {

    /** Labels of the 16 keypad buttons, in the order they appear (row by row). */
    private static final String[] KEY_LABELS = {
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "0", ".", "=", "+"
    };

    /** Text field at the top that shows the number being typed. */
    private JTextField display;

    /** Panel that holds the 4 x 4 keypad buttons. */
    private JPanel keypadPanel;

    /** Panel at the bottom that holds the Clear button and a status label. */
    private JPanel bottomPanel;

    /**
     * Constructor
     * 
     * Builds the calculator window.
     */
    public CalculatorFrame() {
    	
        super("Simple Calculator");

        // Window-level layout: BorderLayout with 5 px gaps
        setLayout(new BorderLayout(5, 5));

        // NORTH region: the display
        add(createDisplay(), BorderLayout.NORTH);

        // CENTER region: the keypad (a panel with its OWN layout manager)
        add(createKeypad(), BorderLayout.CENTER);

        // SOUTH region: the bottom bar (another panel with its own layout manager)
        add(createBottomBar(), BorderLayout.SOUTH);

        setSize(280, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * This method creates the display text field.
     *
     * @return the display component, ready to be placed in the NORTH region
     */
    private JTextField createDisplay() {
    	
        display = new JTextField("0");
        
        // numbers line up on the right
        display.setHorizontalAlignment(JTextField.RIGHT);   
        display.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        
        // user cannot type into it directly
        display.setEditable(false);     
        
        return display;
    }

    /**
     * This method creates the keypad: a JPanel that uses a 4 x 4 GridLayout.
     *
     * @return the keypad panel, ready to be placed in the CENTER region
     */
    private JPanel createKeypad() {
        
    	// Nesting: this panel manages its own children with GridLayout
        keypadPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        for (String label : KEY_LABELS) {
        	
        	// cells fill row by row
            keypadPanel.add(new JButton(label));   
        }
        
        return keypadPanel;
    }

    /**
     * This mehtod Creates the bottom bar: a JPanel that uses a right-aligned FlowLayout.
     *
     * @return the bottom panel, ready to be placed in the SOUTH region
     */
    private JPanel createBottomBar() {
    	
        bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(new JLabel("Ready"));
        bottomPanel.add(new JButton("Clear"));
        
        return bottomPanel;
    }

    /**
     * This method returns the number of buttons on the keypad.
     *
     * @return the number of components inside the keypad panel
     */
    public int getKeyCount() {
    	
        return keypadPanel.getComponentCount();
    }
}
