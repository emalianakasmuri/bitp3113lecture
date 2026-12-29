
package topic13.externaldata.examples;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * This class is the GUI layer of the menu manager. It extends JFrame and
 * implements ActionListener (Topic 11). It never contains SQL: every database
 * request is passed to a ProductDatabase object, which is the data layer.
 *
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class ProductManagerFrame extends JFrame implements ActionListener {

    // Version number required by Serializable classes; removes the Eclipse warning
    private static final long serialVersionUID = 1L;

    // Data layer object that sends SQL to the database
    private ProductDatabase productDatabase;

    // Form fields for a new product
    private JTextField productNoField;
    private JTextField nameField;
    private JTextField priceField;

    // Read-only area that lists the menu loaded from the database
    private JTextArea menuArea;

    // Buttons that start the database operations
    private JButton loadButton;
    private JButton addButton;
    private JButton clearButton;

    // Status line at the bottom of the window
    private JLabel statusLabel;

    /**
     * Creates the window, builds its components and loads the menu from the
     * database for the first time.
     *
     * @param productDatabase the object used to read and change the product table
     */
    public ProductManagerFrame(ProductDatabase productDatabase) {
        super("McDonald's Menu Manager");
        this.productDatabase = productDatabase;

        // An empty border leaves a small margin around the content pane
        JPanel content = new JPanel(new BorderLayout(5, 5));
        content.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        setContentPane(content);

        // Nested layout (Topic 10): form at NORTH, list at CENTER, buttons at SOUTH
        add(createFormPanel(), BorderLayout.NORTH);
        add(createMenuPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        setSize(480, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Show the current menu as soon as the window opens
        loadMenu();
    }

    /**
     * Builds the form with a caption and a text field for each column.
     *
     * @return the form panel
     */
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("New product"));

        productNoField = new JTextField(10);
        nameField = new JTextField(20);
        priceField = new JTextField(10);

        formPanel.add(new JLabel("Product No:"));
        formPanel.add(productNoField);
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Price (RM):"));
        formPanel.add(priceField);
        return formPanel;
    }

    /**
     * Builds the scrollable, read-only list of products.
     *
     * @return the panel that holds the menu list
     */
    private JPanel createMenuPanel() {
        menuArea = new JTextArea();
        menuArea.setEditable(false);

        // A monospaced font keeps the columns of toString() lined up
        menuArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JPanel menuPanel = new JPanel(new BorderLayout());
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu in database"));
        menuPanel.add(new JScrollPane(menuArea), BorderLayout.CENTER);
        return menuPanel;
    }

    /**
     * Builds the buttons and the status line, and registers this frame as
     * the listener of every button.
     *
     * @return the panel that holds the buttons and the status line
     */
    private JPanel createButtonPanel() {
        loadButton = new JButton("Load Menu");
        addButton = new JButton("Add Product");
        clearButton = new JButton("Clear");

        // Event registration (Topic 11): this frame handles all three buttons
        loadButton.addActionListener(this);
        addButton.addActionListener(this);
        clearButton.addActionListener(this);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(loadButton);
        buttons.add(addButton);
        buttons.add(clearButton);

        statusLabel = new JLabel(" ");

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(buttons, BorderLayout.NORTH);
        southPanel.add(statusLabel, BorderLayout.SOUTH);
        return southPanel;
    }

    /**
     * Handles a click on any of the three buttons.
     *
     * @param event the event object that describes the click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        // getSource() tells which button fired the event
        Object source = event.getSource();

        if (source == loadButton) {
            loadMenu();
        } else if (source == addButton) {
            addProduct();
        } else if (source == clearButton) {
            clearForm();
        }
    }

    /**
     * Reads every product from the database and shows it in the menu list.
     */
    private void loadMenu() {
        try {
            ArrayList<Product> products = productDatabase.findAll();

            // Build the text first, then show it in one step
            StringBuilder text = new StringBuilder();
            for (Product product : products) {
                text.append(product).append("\n");
            }
            menuArea.setText(text.toString());
            statusLabel.setText(products.size() + " products loaded from MySQL.");

        } catch (SQLException e) {
            // The GUI shows the problem instead of printing it to the console
            showError("Cannot load the menu.\n" + e.getMessage());
        }
    }

    /**
     * Reads the form, checks the input and adds the product to the database.
     */
    private void addProduct() {
        try {
            // Step 1: Read and check the input (Topic 10 and Topic 12)
            int productNo = Integer.parseInt(productNoField.getText().trim());
            String name = nameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());

            if (name.isEmpty() || price <= 0) {
                showError("Enter a name and a price above RM 0.00.");
                return;
            }

            // Step 2: Pass a Product object to the data layer
            productDatabase.insert(new Product(productNo, name, price));

            // Step 3: Refresh the list so the new product appears
            loadMenu();
            clearForm();
            statusLabel.setText("Product " + productNo + " added.");

        } catch (NumberFormatException e) {
            showError("Product No must be a whole number and Price must be a number.");

        } catch (SQLException e) {
            // e.g. a duplicate product number breaks the primary key rule
            showError("Cannot add the product.\n" + e.getMessage());
        }
    }

    /**
     * Empties the three form fields.
     */
    private void clearForm() {
        productNoField.setText("");
        nameField.setText("");
        priceField.setText("");
    }

    /**
     * Shows an error message in a dialog box.
     *
     * @param message the message to show
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Menu Manager",
                JOptionPane.ERROR_MESSAGE);
    }
}
