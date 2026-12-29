package topic10.guifoundation.examples;

//colours for backgrounds
import java.awt.Color; 

//top-level window (superclass)
import javax.swing.JFrame;   

import javax.swing.JLabel;

//intermediate container
import javax.swing.JPanel;    

/**
 * This method represent a welcome window.  It demonstrate a window definition through
 * inheritance.  The WelcomeWindow IS-A JFrame, so it gets every JFrame method 
 * (setTitle, setSize, add, ...) without writing them again.
 * 
 *  @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class WelcomeWindow extends JFrame {

    // Default width of the window, in pixels
    private static final int WINDOW_WIDTH = 360;

    //Default height of the window, in pixels.
    private static final int WINDOW_HEIGHT = 180;

    // The panel that holds the content of this window.
    private JPanel mainPanel;

    // The label that shows the welcome message.
    private JLabel messageLabel;

    /**
     * Constructor 
     * 
     * Builds the window: sets window properties, then builds and adds the content.
     *
     * @param title text to show in the title bar
     */
    public WelcomeWindow(String title) {
        
    	// super(...) calls the JFrame constructor, which sets the title bar text
        super(title);

        // Window properties are set on "this" object (this IS-A JFrame)
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Build the intermediate container (JPanel uses FlowLayout by default)
        mainPanel = new JPanel();
        mainPanel.setBackground(Color.LIGHT_GRAY);

        // Build a component and add it to the panel (component -> panel)
        messageLabel = new JLabel("Welcome to Java GUI programming!");
        mainPanel.add(messageLabel);

        // Add the panel to the window (panel -> window's content pane)
        add(mainPanel);
    }
}
