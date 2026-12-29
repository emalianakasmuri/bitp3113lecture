
package topic11.eventhandling.examples;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

/**
 * A listener that shows what is inside the event object
 * each time a kiosk button is clicked.
 */
public class EventInfoListener implements ActionListener {

    /** Number of events received so far. */
    private int eventCount;

    /**
     * Called by Java when a registered button is clicked.
     *
     * @param event the event object created by Java for this click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        eventCount++;

        // Step 1: the source is the component that created the event
        JButton source = (JButton) event.getSource();

        // Step 2: read the information stored in the event object
        System.out.println("Event " + eventCount);
        System.out.println("  Event class    : " + event.getClass().getName());
        System.out.println("  Event ID       : " + event.getID()
                + (event.getID() == ActionEvent.ACTION_PERFORMED ? " (ACTION_PERFORMED)" : ""));
        System.out.println("  Source class   : " + source.getClass().getSimpleName());
        System.out.println("  Source text    : " + source.getText());
        System.out.println("  Action command : " + event.getActionCommand());
    }
}
