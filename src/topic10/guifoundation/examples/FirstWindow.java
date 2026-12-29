package topic10.guifoundation.examples;

import javax.swing.JFrame;   // Swing top-level window

/**
 * This class Creates and shows an empty Swing window.
 * This version USES a JFrame object (composition): the class does not extend JFrame.
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class FirstWindow {

    /**
     * Program entry point. 
     * 
     * Builds and shows the window.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
        // Step 1: create the window object; the String is the title bar text
        JFrame frame = new JFrame("My First Window");

        // Step 2: set the size in pixels (width, height)
        frame.setSize(400, 250);

        // Step 3: place the window in the centre of the screen (null = centre of screen)
        frame.setLocationRelativeTo(null);

        // Step 4: end the program when the user clicks the close (X) button.
        // Without this line, the window disappears but the program keeps running.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Step 5: show the window; this is always the LAST step
        frame.setVisible(true);

        System.out.println("Window created: " + frame.getTitle()
                + " (" + frame.getWidth() + " x " + frame.getHeight() + ")");
    }
}
