
package topic11.eventhandling.examples;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Shows which event class each component creates.
 * Every component is registered with the same EventLogger object.
 */
public class EventTypesDemo extends JFrame {

    /** Drink sizes offered for an upsize. */
    private static final String[] SIZES = {"Small", "Medium", "Large"};

    /** Button that creates an ActionEvent. */
    private JButton bigMacButton;

    /** Check box that creates an ItemEvent. */
    private JCheckBox takeawayBox;

    /** Combo box that creates an ItemEvent. */
    private JComboBox<String> sizeBox;

    /** Text field that creates a KeyEvent for each key and an ActionEvent on Enter. */
    private JTextField promoField;

    /** Text area that shows the event log. */
    private JTextArea logArea;

    /**
     * Builds the window and registers the logger with every component.
     */
    public EventTypesDemo() {
        super("Event Types");
        setLayout(new BorderLayout(5, 5));

        bigMacButton = new JButton("Big Mac");
        takeawayBox = new JCheckBox("Takeaway");
        sizeBox = new JComboBox<>(SIZES);
        promoField = new JTextField(6);
        logArea = new JTextArea(10, 48);
        logArea.setEditable(false);
        logArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        // One listener object, registered with each source for the right event
        EventLogger logger = new EventLogger(logArea);
        bigMacButton.addActionListener(logger);   // ActionEvent
        takeawayBox.addItemListener(logger);      // ItemEvent
        sizeBox.addItemListener(logger);          // ItemEvent
        promoField.addKeyListener(logger);        // KeyEvent
        promoField.addActionListener(logger);     // ActionEvent when Enter is pressed

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controls.add(bigMacButton);
        controls.add(takeawayBox);
        controls.add(sizeBox);
        controls.add(new JLabel("Promo:"));
        controls.add(promoField);

        add(controls, BorderLayout.NORTH);
        add(new JScrollPane(logArea), BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Returns the Big Mac button (used by the testing program only).
     *
     * @return the button
     */
    public JButton getBigMacButton() {
        return bigMacButton;
    }

    /**
     * Returns the takeaway check box (used by the testing program only).
     *
     * @return the check box
     */
    public JCheckBox getTakeawayBox() {
        return takeawayBox;
    }

    /**
     * Returns the size combo box (used by the testing program only).
     *
     * @return the combo box
     */
    public JComboBox<String> getSizeBox() {
        return sizeBox;
    }

    /**
     * Returns the promo code field (used by the testing program only).
     *
     * @return the text field
     */
    public JTextField getPromoField() {
        return promoField;
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        new EventTypesDemo().setVisible(true);
    }
}
