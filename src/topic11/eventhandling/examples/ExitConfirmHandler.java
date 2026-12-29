
package topic11.eventhandling.examples;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * An adapter class: WindowAdapter already has empty bodies for all seven
 * WindowListener methods, so only windowClosing() is overridden here.
 */
public class ExitConfirmHandler extends WindowAdapter {

    /** The window that asks for confirmation. */
    private JFrame frame;

    /**
     * Creates the handler.
     *
     * @param frame the window to close after confirmation
     */
    public ExitConfirmHandler(JFrame frame) {
        this.frame = frame;
    }

    /**
     * Called when the user clicks the X button of the window.
     *
     * @param event the window event
     */
    @Override
    public void windowClosing(WindowEvent event) {
        int answer = JOptionPane.showConfirmDialog(frame,
                "Close the kiosk window?", "Confirm Exit",
                JOptionPane.YES_NO_OPTION);

        // Overriding only the method needed; the other six stay empty
        if (answer == JOptionPane.YES_OPTION) {
            frame.dispose();
            System.exit(0);
        }
    }
}
