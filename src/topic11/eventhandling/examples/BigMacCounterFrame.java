
package topic11.eventhandling.examples;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * The event source side of the delegation event model.
 * The frame owns the button but delegates the click to
 * a separate listener object, BigMacButtonListener.
 */
public class BigMacCounterFrame extends JFrame {

    /** Price of one Big Mac, in RM. */
    public static final double BIG_MAC_PRICE = 16.90;

    /** Button that adds one Big Mac; it is the event source. */
    private JButton addButton;

    /** Label that shows the quantity and the amount. */
    private JLabel statusLabel;

    /** Number of Big Macs added so far. */
    private int quantity;

    /**
     * Builds the window and registers the listener with the button.
     */
    public BigMacCounterFrame() {
        super("Big Mac Counter");
        setLayout(new BorderLayout(10, 10));

        statusLabel = new JLabel(statusText(), SwingConstants.CENTER);
        addButton = new JButton("Add Big Mac");

        // Delegation: the button hands every click to this listener object
        addButton.addActionListener(new BigMacButtonListener(this));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        add(statusLabel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setSize(330, 140);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Adds one Big Mac and refreshes the label.
     * The listener calls this method; the frame decides what to show.
     */
    public void addBigMac() {
        quantity++;
        statusLabel.setText(statusText());
    }

    /**
     * Builds the text of the status label.
     *
     * @return for example "Big Mac ordered: 2   Amount: RM 33.80"
     */
    private String statusText() {
        return String.format("Big Mac ordered: %d   Amount: RM %.2f",
                quantity, quantity * BIG_MAC_PRICE);
    }

    /**
     * Returns the Add Big Mac button (used by the testing program only).
     *
     * @return the add button
     */
    public JButton getAddButton() {
        return addButton;
    }
}
