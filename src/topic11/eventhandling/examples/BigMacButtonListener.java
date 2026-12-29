
package topic11.eventhandling.examples;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The event listener side of the delegation event model.
 * It is a separate top-level class that implements ActionListener.
 */
public class BigMacButtonListener implements ActionListener {

    /** The window to update when the button is clicked. */
    private BigMacCounterFrame frame;

    /**
     * Creates the listener and remembers the window it must update.
     *
     * @param frame the window that owns the button
     */
    public BigMacButtonListener(BigMacCounterFrame frame) {
        this.frame = frame;
    }

    /**
     * Event handler: Java calls this method once for every click.
     *
     * @param event the ActionEvent object that describes the click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        // Handling: ask the window to add one Big Mac
        frame.addBigMac();
        System.out.println("Handled: " + event.getActionCommand());
    }
}
