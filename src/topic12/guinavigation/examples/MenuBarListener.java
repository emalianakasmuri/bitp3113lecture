package topic12.guinavigation.examples;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * This class handles every menu item in the menu bar. 
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class MenuBarListener implements ActionListener {

    /** 
     * The window that owns the menu bar; needed to close it. 
     */
    private JFrame frame;

    /** 
     * Label that reports the chosen menu item. 
     */
    private JLabel statusLabel;

    /**
     * Constructor that stores the references that the handler needs.
     *
     * @param frame       the window to close when Exit is chosen
     * @param statusLabel the label that shows the result
     */
    public MenuBarListener(JFrame frame, JLabel statusLabel) {
    	
        this.frame = frame;
        this.statusLabel = statusLabel;
    }

    /**
     * This method decides what to do from the action of the chosen menu item.
     *
     * @param e the event object created by the menu item
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        
    		// The action command of a JMenuItem is its text by default
        String command = e.getActionCommand();

        // Process the menu item selection based on the command
        switch (command) {
        
            case "newNote":
                statusLabel.setText("A new note is started.");
                break;
                
            case "home":
                statusLabel.setText("Showing the Home screen.");
                break;
                
            case "settings":
                statusLabel.setText("Showing the Settings screen.");
                break;
                
            case "about":
                statusLabel.setText("Notes App, BITP3113 Topic 12.");
                break;
                
            case "exit":
                // dispose() closes the window and frees its resources
                frame.dispose();
                break;
                
            default:
                statusLabel.setText("Unknown command: " + command);
        }
    }
}
