package topic12.guinavigation.examples;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * The class represents a wizard window with three screens stacked by a
 * CardLayout. 
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class CardFrame extends JFrame {

    /** 
     * Version number for Serializable classes; removes the Eclipse warning. 
     */
    private static final long serialVersionUID = 1L;

    /** 
     * Name of the welcome screen; used by CardLayout.show(). 
     */
    public static final String WELCOME = "WELCOME";

    /** 
     * Name of the details screen. 
     */
    public static final String DETAILS = "DETAILS";

    /** 
     * Name of the summary screen. 
     */
    public static final String SUMMARY = "SUMMARY";

    /** 
     * The layout manager that stacks the screens like a deck of cards. 
     */
    private CardLayout cardLayout;

    /** 
     * The container that holds all screens; it uses cardLayout. 
     * */
    private JPanel screenPanel;

    /**
     * Constructor
     * 
     * Builds the three screens and puts them into one CardLayout panel.
     */
    public CardFrame() {
    	
    		// Set the frame property
        super("Three-Screen Wizard - CardLayout");
        setSize(380, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel and override to card layout
        cardLayout = new CardLayout();
        screenPanel = new JPanel(cardLayout);

        // One listener object handles every navigation button
        CardButtonListener listener = new CardButtonListener(
        		cardLayout, screenPanel);
        
        // Build screens
        JPanel welcomeScreen = buildScreen("Welcome! Click Start to begin.", 
        		"Start", DETAILS, null, null, listener);
        JPanel detailsScreen = buildScreen("Details: fill in the form", 
        		"Next", SUMMARY, "Back", WELCOME, listener);
        JPanel summaryScreen = buildScreen("Summary: check the details", 
        		"Home", WELCOME, "Back", DETAILS, listener);

        // Each screen is added with a unique name (its card name)
        screenPanel.add(welcomeScreen, WELCOME);
        screenPanel.add(detailsScreen, DETAILS);
        screenPanel.add(summaryScreen, SUMMARY);

        add(screenPanel, BorderLayout.CENTER);

    }

    /**
     * This method builds one screen with a title in the centre and 
	 * two buttons at the bottom. 
	 * 
	 * The action command of each button is the name of the screen
     * it leads to, so the listener knows where to go.
     *
     * @param title       the text in the middle of the screen
     * @param forwardText text of the forward button
     * @param forwardTo   card name that the forward button shows
     * @param backText    text of the back button, or null for no back button
     * @param backTo      card name that the back button shows, or null
     * @param listener    the listener registered on every button
     * 
     * @return the finished screen panel
     */
    private JPanel buildScreen(String title, String forwardText, String forwardTo,
            String backText, String backTo, CardButtonListener listener) {
    	
    		// Define the panel that holds the the screen
        JPanel screen = new JPanel(new BorderLayout());
        screen.add(new JLabel(title, SwingConstants.CENTER), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        // A back button is only added when a previous screen exists
        if (backText != null) {
        	
            JButton backButton = new JButton(backText);
            
            // The action command carries the destination card name
            backButton.setActionCommand(backTo);
            
            // Register to listener
            backButton.addActionListener(listener);
            
            // Add to panel
            buttonPanel.add(backButton);
        }

        // Define forward button
        JButton forwardButton = new JButton(forwardText);
        forwardButton.setActionCommand(forwardTo);
        forwardButton.addActionListener(listener);
        buttonPanel.add(forwardButton);

        // Add panel to screen
        screen.add(buttonPanel, BorderLayout.SOUTH);
        
        return screen;
    }
}
