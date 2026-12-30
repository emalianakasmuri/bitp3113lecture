package topic12.guinavigation.examples;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;

/**
 * This class closes the window that it is given. 
 * Any window can reuse this listener.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class CloseWindowListener implements ActionListener {

    /** 
     * The window to close. 
     */
    private JFrame window;

    /**
     * Constructor
     * 
     * Stores the window to close.
     *
     * @param window the window that this listener closes
     */
    public CloseWindowListener(JFrame window) {
    	
        this.window = window;
    }

    /**
     * Closes the window and frees its resources.
     *
     * @param e the event object created by the button
     */
    @Override
    public void actionPerformed(ActionEvent e) {
    	
        // dispose() removes the window; the program keeps running while
        // another window (the main window) is still open
        window.dispose();
    }
}
