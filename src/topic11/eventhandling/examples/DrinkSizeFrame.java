
package topic11.eventhandling.examples;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * The frame itself is the listener: it implements ActionListener,
 * and getSource() tells which of the three size buttons was clicked.
 * The Reset button uses a lambda expression instead.
 */
public class DrinkSizeFrame extends JFrame implements ActionListener {

    /** Price of a small Coca-Cola, in RM (product 104 on the menu). */
    public static final double SMALL_PRICE = 4.50;

    /** Extra charge to upsize to medium, in RM. */
    public static final double MEDIUM_EXTRA = 1.00;

    /** Extra charge to upsize to large, in RM. */
    public static final double LARGE_EXTRA = 2.00;

    /** Button for a small drink. */
    private JButton smallButton;

    /** Button for a medium drink. */
    private JButton mediumButton;

    /** Button for a large drink. */
    private JButton largeButton;

    /** Button that clears the choice. */
    private JButton resetButton;

    /** Label that shows the chosen size and price. */
    private JLabel priceLabel;

    /**
     * Builds the window and registers the listeners.
     */
    public DrinkSizeFrame() {
        super("Coca-Cola Size");
        setLayout(new BorderLayout(10, 10));

        smallButton = new JButton("Small");
        mediumButton = new JButton("Medium");
        largeButton = new JButton("Large");
        resetButton = new JButton("Reset");
        priceLabel = new JLabel("Choose a size", SwingConstants.CENTER);

        // Way 2: the frame is the listener, so "this" is registered
        smallButton.addActionListener(this);
        mediumButton.addActionListener(this);
        largeButton.addActionListener(this);

        // Way 3: a lambda expression gives the body of actionPerformed() directly
        resetButton.addActionListener(event -> priceLabel.setText("Choose a size"));

        // Way 4: a top-level class that extends WindowAdapter (an adapter class)
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new ExitConfirmHandler(this));

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(smallButton);
        buttons.add(mediumButton);
        buttons.add(largeButton);
        buttons.add(resetButton);
        add(priceLabel, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        setSize(380, 140);
        setLocationRelativeTo(null);
    }

    /**
     * One handler for three buttons: getSource() identifies the button.
     *
     * @param event the click event
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        Object source = event.getSource();
        double price = SMALL_PRICE;
        String size = "Small";

        // Compare references: which button object created this event?
        if (source == mediumButton) {
            price = SMALL_PRICE + MEDIUM_EXTRA;
            size = "Medium";
        } else if (source == largeButton) {
            price = SMALL_PRICE + LARGE_EXTRA;
            size = "Large";
        }
        priceLabel.setText(String.format("%s Coca-Cola: RM %.2f", size, price));
    }

    /**
     * Returns the text of the price label (used by the testing program only).
     *
     * @return the label text
     */
    public String getPriceText() {
        return priceLabel.getText();
    }

    /**
     * Returns the large button (used by the testing program only).
     *
     * @return the large button
     */
    public JButton getLargeButton() {
        return largeButton;
    }

    /**
     * Returns the medium button (used by the testing program only).
     *
     * @return the medium button
     */
    public JButton getMediumButton() {
        return mediumButton;
    }

    /**
     * Returns the reset button (used by the testing program only).
     *
     * @return the reset button
     */
    public JButton getResetButton() {
        return resetButton;
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        new DrinkSizeFrame().setVisible(true);
    }
}
