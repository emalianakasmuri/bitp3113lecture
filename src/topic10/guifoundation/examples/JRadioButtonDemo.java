package topic10.guifoundation.examples;

import java.awt.FlowLayout;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

/**
 * This class represents a small window that lets the user choose one class session:
 * Morning or Evening. 
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class JRadioButtonDemo extends JFrame {

    /** Radio button for the morning session. */
    private JRadioButton morningRadio;

    /** Radio button for the evening session. */
    private JRadioButton eveningRadio;

    /** Group that links the radio buttons so only one can be on. */
    private ButtonGroup sessionGroup;

    /**
     * Constructor
     * 
     * Builds the window: a caption followed by two radio buttons in one row.
     */
    public JRadioButtonDemo() {
    	
        super("Class Session");

        // FlowLayout keeps the caption and the buttons side by side
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.add(new JLabel("Session:"));

        // Step 1: create one radio button per option; Morning is on at the start
        morningRadio = new JRadioButton("Morning", true);
        eveningRadio = new JRadioButton("Evening");

        // Step 2: put both buttons into ONE ButtonGroup to make them
        // mutually exclusive (selecting one clears the other)
        sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(eveningRadio);

        // Step 3: add each BUTTON to the panel; the group itself is not
        // visible, so it is never added to a container
        panel.add(morningRadio);
        panel.add(eveningRadio);

        add(panel);
        
        // Size the window to fit the caption and both buttons
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * This method selects the evening session from code.  The morning button is cleared 
     * automatically because both buttons are in the same ButtonGroup.
     */
    public void chooseEvening() {
    	
        eveningRadio.setSelected(true);
    }

    /**
     * This method returns the text of the session that is currently selected.
     *
     * @return "Morning" or "Evening"
     */
    public String getChosenSession() {
    	
        if (morningRadio.isSelected()) {
        	
            return morningRadio.getText();
        }
        
        return eveningRadio.getText();
    }

    /**
     * This method returns how many buttons belong to the session group.
     *
     * @return the number of buttons in the group
     */
    public int getGroupSize() {
    	
        return sessionGroup.getButtonCount();
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
        JRadioButtonDemo window = new JRadioButtonDemo();
        window.setVisible(true);
        System.out.println("Buttons in group: " + window.getGroupSize());
        System.out.println("At the start: " + window.getChosenSession());

        // Choosing Evening clears Morning, because they share one group
        window.chooseEvening();
        System.out.println("After chooseEvening(): " + window.getChosenSession());
    }
}