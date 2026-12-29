
package topic11.eventhandling.examples;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Listener 1 of the Add French Fries button.
 */
public class FriesListener implements ActionListener {

    /** The window to update. */
    private RegistrationFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the window that owns the button
     */
    public FriesListener(RegistrationFrame frame) {
        this.frame = frame;
    }

    /**
     * Adds one French Fries.
     *
     * @param event the click event
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        frame.addFries();
        System.out.println("FriesListener : one French Fries added");
    }
}
