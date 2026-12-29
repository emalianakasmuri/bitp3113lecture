
package topic11.eventhandling.examples;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Listener 2 of the Add French Fries button.
 * It does not change the order; it only records that a click happened.
 */
public class AuditListener implements ActionListener {

    /** Number of clicks recorded so far. */
    private int clickCount;

    /**
     * Records one click.
     *
     * @param event the click event
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        clickCount++;
        System.out.println("AuditListener : click " + clickCount + " on \"" + event.getActionCommand() + "\"");
    }
}
