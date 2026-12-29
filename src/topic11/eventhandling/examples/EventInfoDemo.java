
package topic11.eventhandling.examples;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

/**
 * A small window with two product buttons. Each click is an event,
 * and EventInfoListener prints the details of the event object.
 */
public class EventInfoDemo extends JFrame {

    /** Button for product 101, Big Mac; it is an event source. */
    private JButton bigMacButton;

    /** Button for product 104, Coca-Cola; it is an event source. */
    private JButton colaButton;

    /**
     * Builds the window and registers one listener with both buttons.
     */
    public EventInfoDemo() {
        super("Event Information");
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 20));

        // Step 1: create the event sources
        bigMacButton = new JButton("Big Mac");
        colaButton = new JButton("Coca-Cola");

        // Step 2: give each button its own action command
        bigMacButton.setActionCommand("ADD_101");
        colaButton.setActionCommand("ADD_104");

        // Step 3: register one listener object with both sources
        EventInfoListener listener = new EventInfoListener();
        bigMacButton.addActionListener(listener);
        colaButton.addActionListener(listener);

        add(bigMacButton);
        add(colaButton);

        setSize(320, 120);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Returns the Big Mac button (used by the testing program only).
     *
     * @return the Big Mac button
     */
    public JButton getBigMacButton() {
        return bigMacButton;
    }

    /**
     * Returns the Coca-Cola button (used by the testing program only).
     *
     * @return the Coca-Cola button
     */
    public JButton getColaButton() {
        return colaButton;
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        EventInfoDemo window = new EventInfoDemo();
        window.setVisible(true);
        System.out.println("Window shown. Waiting for events...");
    }
}
