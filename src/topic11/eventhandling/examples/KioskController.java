
package topic11.eventhandling.examples;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowEvent;

/**
 * The link between the View (KioskFrame) and the Model (KioskOrder).
 * It implements two listener interfaces, so it receives both
 * ActionEvent and ItemEvent objects from the screen.
 */
public class KioskController implements ActionListener, ItemListener {

    /** The screen that creates the events and shows the results. */
    private KioskFrame view;

    /** The order that is being built (the model). */
    private KioskOrder order;

    /**
     * Creates the controller.
     *
     * @param view  the kiosk screen
     * @param order the order to update
     */
    public KioskController(KioskFrame view, KioskOrder order) {
        this.view = view;
        this.order = order;
    }

    /**
     * Handles buttons and menu items. The action command tells which one.
     *
     * @param event the action event
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        String command = event.getActionCommand();

        if (command.equals(KioskFrame.ADD)) {
            addToOrder();
        } else if (command.equals(KioskFrame.CLEAR) || command.equals(KioskFrame.NEW_ORDER)) {
            startNewOrder();
        } else if (command.equals(KioskFrame.PAY)) {
            pay();
        } else if (command.equals(KioskFrame.EXIT)) {
            // Ask the window to close; ExitConfirmHandler then asks for confirmation
            view.dispatchEvent(new WindowEvent(view, WindowEvent.WINDOW_CLOSING));
        }
    }

    /**
     * Handles the takeaway check box.
     *
     * @param event the item event
     */
    @Override
    public void itemStateChanged(ItemEvent event) {
        order.setTakeaway(event.getStateChange() == ItemEvent.SELECTED);
        view.showOrder(order);
    }

    /**
     * Adds the chosen product and quantity to the order.
     */
    private void addToOrder() {
        Product product = view.getSelectedProduct();
        int quantity = view.getSelectedQuantity();
        order.addProduct(product, quantity);
        view.showOrder(order);
    }

    /**
     * Clears the order and the screen.
     */
    private void startNewOrder() {
        order.clear();
        view.setTakeaway(false);
        view.showOrder(order);
    }

    /**
     * Shows the amount to pay, then starts a new order.
     */
    private void pay() {
        if (order.isEmpty()) {
            view.showMessage("Please add at least one product.");
            return;
        }
        String type = order.isTakeaway() ? "Takeaway" : "Dine-in";
        view.showMessage(String.format("%s order%nAmount to pay: RM %.2f%nThank you!",
                type, order.getTotal()));
        startNewOrder();
    }
}
