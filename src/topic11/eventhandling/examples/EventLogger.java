
package topic11.eventhandling.examples;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.AbstractButton;
import javax.swing.JTextArea;

/**
 * Implements three listener interfaces, so one object can listen to
 * buttons (ActionEvent), check boxes and combo boxes (ItemEvent)
 * and text fields (KeyEvent).
 */
public class EventLogger implements ActionListener, ItemListener, KeyListener {

    /** Text area where every event is written as one line. */
    private JTextArea logArea;

    /**
     * Creates a logger that writes into the given text area.
     *
     * @param logArea the text area used as the event log
     */
    public EventLogger(JTextArea logArea) {
        this.logArea = logArea;
    }

    /**
     * Handles an ActionEvent from a button or from Enter in a text field.
     *
     * @param event the action event
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        log("ActionEvent", event.getSource(), event.getActionCommand());
    }

    /**
     * Handles an ItemEvent from a check box or a combo box.
     *
     * @param event the item event
     */
    @Override
    public void itemStateChanged(ItemEvent event) {
        // A combo box reports DESELECTED for the old item and SELECTED for the new one
        String state = (event.getStateChange() == ItemEvent.SELECTED) ? "SELECTED" : "DESELECTED";

        // getItem() returns the chosen item of a combo box, but the check box itself
        // for a JCheckBox, so the text of the check box is used instead
        Object item = event.getItem();
        String itemName = item.toString();
        if (item instanceof AbstractButton) {
            itemName = ((AbstractButton) item).getText();
        }
        log("ItemEvent", event.getSource(), itemName + " " + state);
    }

    /**
     * Handles a KeyEvent when a character is typed.
     *
     * @param event the key event
     */
    @Override
    public void keyTyped(KeyEvent event) {
        log("KeyEvent", event.getSource(), "typed '" + event.getKeyChar() + "'");
    }

    /**
     * Not needed in this program, but every method of an interface must have a body.
     *
     * @param event the key event
     */
    @Override
    public void keyPressed(KeyEvent event) {
        // Left empty on purpose
    }

    /**
     * Not needed in this program, but every method of an interface must have a body.
     *
     * @param event the key event
     */
    @Override
    public void keyReleased(KeyEvent event) {
        // Left empty on purpose
    }

    /**
     * Writes one line in the log, e.g. "ActionEvent from JButton : Big Mac".
     *
     * @param eventType the name of the event class
     * @param source    the component that created the event
     * @param detail    extra information about the event
     */
    private void log(String eventType, Object source, String detail) {
        String sourceName = source.getClass().getSimpleName();
        logArea.append(String.format("%-11s from %-10s : %s%n", eventType, sourceName, detail));
    }
}
