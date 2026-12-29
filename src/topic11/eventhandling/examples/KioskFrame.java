
package topic11.eventhandling.examples;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * The View of the kiosk. It builds the screen and offers methods to
 * read the user's choices and to show results. It holds no rules about
 * the order; every event is sent to the controller.
 */
public class KioskFrame extends JFrame {

    /** Action command of the Add to Order button. */
    public static final String ADD = "ADD";

    /** Action command of the Clear button. */
    public static final String CLEAR = "CLEAR";

    /** Action command of the Pay button. */
    public static final String PAY = "PAY";

    /** Action command of the File > New Order menu item. */
    public static final String NEW_ORDER = "NEW_ORDER";

    /** Action command of the File > Exit menu item. */
    public static final String EXIT = "EXIT";

    /** Quantities that the customer can choose. */
    private static final Integer[] QUANTITIES = {1, 2, 3, 4, 5, 6, 7, 8, 9};

    /** Drop-down list of menu products. */
    private JComboBox<Product> productBox;

    /** Drop-down list of quantities. */
    private JComboBox<Integer> quantityBox;

    /** Button that adds the chosen product to the order. */
    private JButton addButton;

    /** Button that removes all lines from the order. */
    private JButton clearButton;

    /** Button that pays for the order. */
    private JButton payButton;

    /** Check box for a takeaway order (cleared means dine-in). */
    private JCheckBox takeawayBox;

    /** Text area that lists the order lines. */
    private JTextArea orderArea;

    /** Label that shows the order total in RM. */
    private JLabel totalLabel;

    /** Menu item File > New Order. */
    private JMenuItem newOrderItem;

    /** Menu item File > Exit. */
    private JMenuItem exitItem;

    /**
     * Builds the kiosk screen.
     *
     * @param menu the products to offer in the product list
     */
    public KioskFrame(ArrayList<Product> menu) {
        super("McDonald's Self-Order Kiosk");
        setLayout(new BorderLayout(5, 5));

        // NORTH: choose a product and a quantity
        productBox = new JComboBox<>(menu.toArray(new Product[0]));
        quantityBox = new JComboBox<>(QUANTITIES);
        addButton = new JButton("Add to Order");
        addButton.setActionCommand(ADD);
        JPanel north = new JPanel(new FlowLayout(FlowLayout.LEFT));
        north.add(new JLabel("Product:"));
        north.add(productBox);
        north.add(new JLabel("Qty:"));
        north.add(quantityBox);
        north.add(addButton);

        // CENTER: the order list
        orderArea = new JTextArea(8, 36);
        orderArea.setEditable(false);
        orderArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        // SOUTH: order type, total and the two buttons
        takeawayBox = new JCheckBox("Takeaway");
        totalLabel = new JLabel();
        clearButton = new JButton("Clear");
        clearButton.setActionCommand(CLEAR);
        payButton = new JButton("Pay");
        payButton.setActionCommand(PAY);
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(takeawayBox);
        south.add(totalLabel);
        south.add(clearButton);
        south.add(payButton);

        // Menu bar: File > New Order, Exit
        newOrderItem = new JMenuItem("New Order");
        newOrderItem.setActionCommand(NEW_ORDER);
        exitItem = new JMenuItem("Exit");
        exitItem.setActionCommand(EXIT);
        JMenu fileMenu = new JMenu("File");
        fileMenu.add(newOrderItem);
        fileMenu.add(exitItem);
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        add(north, BorderLayout.NORTH);
        add(new JScrollPane(orderArea), BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);

        showOrder(new KioskOrder());
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }

    /**
     * Registers the controller with every event source of the screen.
     * This is the registration step of event handling.
     *
     * @param controller the object that handles all kiosk events
     */
    public void registerController(KioskController controller) {
        addButton.addActionListener(controller);     // ActionEvent
        clearButton.addActionListener(controller);   // ActionEvent
        payButton.addActionListener(controller);     // ActionEvent
        newOrderItem.addActionListener(controller);  // ActionEvent from a menu item
        exitItem.addActionListener(controller);      // ActionEvent from a menu item
        takeawayBox.addItemListener(controller);     // ItemEvent
        addWindowListener(new ExitConfirmHandler(this)); // WindowEvent
    }

    /**
     * Returns the product chosen in the product list.
     *
     * @return the selected product
     */
    public Product getSelectedProduct() {
        return (Product) productBox.getSelectedItem();
    }

    /**
     * Returns the quantity chosen in the quantity list.
     *
     * @return the selected quantity (1 to 9)
     */
    public int getSelectedQuantity() {
        return (Integer) quantityBox.getSelectedItem();
    }

    /**
     * Shows all lines of the order and its total.
     *
     * @param order the order to display
     */
    public void showOrder(KioskOrder order) {
        StringBuilder text = new StringBuilder();
        text.append(order.isTakeaway() ? "Order type: Takeaway\n" : "Order type: Dine-in\n");
        text.append("--------------------------------------\n");
        for (OrderedProduct line : order.getOrderedProducts()) {
            text.append(line).append('\n');
        }
        orderArea.setText(text.toString());
        totalLabel.setText(String.format("Total: RM %.2f", order.getTotal()));
    }

    /**
     * Sets the takeaway check box without the user clicking it.
     *
     * @param takeaway true to tick the check box
     */
    public void setTakeaway(boolean takeaway) {
        takeawayBox.setSelected(takeaway);
    }

    /**
     * Shows a message in a dialog box.
     *
     * @param message the message to show
     */
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Kiosk", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Returns the product list (used by the testing program only).
     *
     * @return the product combo box
     */
    public JComboBox<Product> getProductBox() {
        return productBox;
    }

    /**
     * Returns the quantity list (used by the testing program only).
     *
     * @return the quantity combo box
     */
    public JComboBox<Integer> getQuantityBox() {
        return quantityBox;
    }

    /**
     * Returns the Add to Order button (used by the testing program only).
     *
     * @return the add button
     */
    public JButton getAddButton() {
        return addButton;
    }

    /**
     * Returns the takeaway check box (used by the testing program only).
     *
     * @return the check box
     */
    public JCheckBox getTakeawayBox() {
        return takeawayBox;
    }
}
