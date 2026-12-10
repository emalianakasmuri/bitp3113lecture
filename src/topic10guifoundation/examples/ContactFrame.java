package topic10guifoundation.examples;


import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * This class represents a small contact form that demonstrate how two JPanels with 
 * different layout manager are nested inside the content pane of a JFrame. 
 * The window uses BorderLayout; a GridLayout panel holds
 * the form in CENTER and a FlowLayout panel holds the buttons in SOUTH.
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class ContactFrame extends JFrame {

    /** Width of each text field, measured in columns (characters). */
    private static final int FIELD_COLUMNS = 15;

    /** Panel that holds the form captions and text fields (GridLayout). */
    private JPanel formPanel;

    /** Panel that holds the OK and Cancel buttons (FlowLayout). */
    private JPanel buttonPanel;

    /**
     * Constructor
     * 
     * Builds the window and its two nested panels.
     */
    public ContactFrame() {
    	
        super("New Contact");

        // The content pane of a JFrame uses BorderLayout by default;
        // gaps of 5 px are added here to separate the two panels
        setLayout(new BorderLayout(5, 5));

        // Panel 1: layout manager given in the constructor (2 rows x 2 columns)
        formPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        // margin around the form
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10)); 
        formPanel.add(new JLabel("Name:"));
        formPanel.add(new JTextField(FIELD_COLUMNS));
        formPanel.add(new JLabel("Email:"));
        formPanel.add(new JTextField(FIELD_COLUMNS));

        // Panel 2: no layout given, so it uses FlowLayout (centre aligned) by default
        buttonPanel = new JPanel();
        buttonPanel.add(new JButton("OK"));
        buttonPanel.add(new JButton("Cancel"));

        // Each panel is added to the content pane as ONE component
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // size the window to fit both panels
        pack();   
        // centre of the screen
        setLocationRelativeTo(null);              
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * This method returns the number of components inside the form panel.
     *
     * @return the component count of formPanel
     */
    public int getFormComponentCount() {
    	
        return formPanel.getComponentCount();
    }

    /**
     * This method returns the number of components inside the button panel.
     *
     * @return the component count of buttonPanel
     */
    public int getButtonComponentCount() {
    	
        return buttonPanel.getComponentCount();
    }
    
}
