
package topic11.eventhandling.examples;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

/**
 * Listener of the Kiosk locked check box.
 */
public class LockListener implements ItemListener {

    /** The window to lock or unlock. */
    private RegistrationFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the window that owns the check box
     */
    public LockListener(RegistrationFrame frame) {
        this.frame = frame;
    }

    /**
     * Called when the check box is ticked or cleared.
     *
     * @param event the item event
     */
    @Override
    public void itemStateChanged(ItemEvent event) {
        if (event.getStateChange() == ItemEvent.SELECTED) {
            frame.lockKiosk();      // ticked: remove the fries listener
        } else {
            frame.unlockKiosk();    // cleared: register it again
        }
    }
}
