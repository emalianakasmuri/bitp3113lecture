
package topic11.eventhandling.examples;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * One button with two registered listeners, and a check box that
 * removes or adds one of them while the program is running.
 */
public class RegistrationFrame extends JFrame {

    /** Price of one French Fries, in RM. */
    public static final double FRIES_PRICE = 4.90;

    /** Button that adds one French Fries; it is the event source. */
    private JButton addFriesButton;

    /** Check box that locks the kiosk; it is a second event source. */
    private JCheckBox lockBox;

    /** Label that shows the quantity and amount of fries. */
    private JLabel statusLabel;

    /** Listener that adds fries to the order. */
    private FriesListener friesListener;

    /** Number of French Fries added so far. */
    private int quantity;

    /**
     * Builds the window and registers the listeners.
     */
    public RegistrationFrame() {
        super("Kiosk Lock");
        setLayout(new BorderLayout(10, 10));

        addFriesButton = new JButton("Add French Fries");
        lockBox = new JCheckBox("Kiosk locked");
        statusLabel = new JLabel(statusText(), SwingConstants.CENTER);

        // Registration 1: one source can have many listeners
        friesListener = new FriesListener(this);
        addFriesButton.addActionListener(friesListener);
        addFriesButton.addActionListener(new AuditListener());

        // Registration 2: the check box has its own listener for ItemEvent
        lockBox.addItemListener(new LockListener(this));

        JPanel south = new JPanel(new FlowLayout());
        south.add(addFriesButton);
        south.add(lockBox);
        add(statusLabel, BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);

        setSize(380, 140);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Locks the kiosk: the fries listener is removed, so clicks no longer add fries.
     */
    public void lockKiosk() {
        addFriesButton.removeActionListener(friesListener);
        statusLabel.setText("Kiosk locked. Please wait for the crew.");
        System.out.println("FriesListener removed");
    }

    /**
     * Unlocks the kiosk: the fries listener is registered again.
     */
    public void unlockKiosk() {
        addFriesButton.addActionListener(friesListener);
        statusLabel.setText(statusText());
        System.out.println("FriesListener added again");
    }

    /**
     * Adds one French Fries and refreshes the label.
     */
    public void addFries() {
        quantity++;
        statusLabel.setText(statusText());
    }

    /**
     * Builds the text of the status label.
     *
     * @return for example "French Fries ordered: 1   Amount: RM 4.90"
     */
    private String statusText() {
        return String.format("French Fries ordered: %d   Amount: RM %.2f",
                quantity, quantity * FRIES_PRICE);
    }

    /**
     * Returns the add button (used by the testing program only).
     *
     * @return the add button
     */
    public JButton getAddFriesButton() {
        return addFriesButton;
    }

    /**
     * Returns the lock check box (used by the testing program only).
     *
     * @return the check box
     */
    public JCheckBox getLockBox() {
        return lockBox;
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        new RegistrationFrame().setVisible(true);
    }
}
