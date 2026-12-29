package topic10.guifoundation.examples;

import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/**
 * This class represents a small window with a caption and a drop-down list of 
 * years of study.
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class JComboBoxDemo extends JFrame {
	
	/** How many times larger than its normal size the list is drawn. */
    private static final int SIZE_FACTOR = 3;

    /** Years of study shown in the drop-down list at the start. */
    private static final String[] YEARS = {"Year 1", "Year 2", "Year 3"};

    /** Drop-down list of years of study; only one can be chosen. */
    private JComboBox<String> yearBox;

    /**
     * Constructor
     * 
     * Builds the window: a caption followed by the combo box in one row.
     */
    public JComboBoxDemo() {
    	
        super("Year of Study");

        // FlowLayout keeps the caption and the combo box side by side
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.add(new JLabel("Year of study:"));

        // Step 1: create the combo box from an array of items
        yearBox = new JComboBox<>(YEARS);

        // Step 2: add one more item, then choose "Year 2" (index 1) at the start
        yearBox.addItem("Year 4");
        yearBox.setSelectedIndex(1);
        
        // Step 3: put the list in a scroll pane, so a long list can scroll
        JScrollPane listScroll = new JScrollPane(yearBox);
        
        // Make the list 3 times its normal width and height:
        // read its preferred size, then set a new preferred size 3 times bigger
        Dimension normalSize = listScroll.getPreferredSize();
        listScroll.setPreferredSize(new Dimension(normalSize.width * SIZE_FACTOR,
                normalSize.height));

        // Step 3: add the combo box to the container
        panel.add(listScroll);

        add(panel);
        // Size the window to fit the caption and the combo box
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * This method returns the year that is currently chosen.
     *
     * @return the chosen year, for example "Year 2"
     */
    public String getChosenYear() {
    	
        // getSelectedItem() returns an Object, so it is cast to String
        return (String) yearBox.getSelectedItem();
    }

    /**
     * This method returns the number of items in the combo box.
     *
     * @return the item count
     */
    public int getYearCount() {
    	
        return yearBox.getItemCount();
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
        JComboBoxDemo window = new JComboBoxDemo();
        window.setVisible(true);
        
        // Prints the starting choice and how many items the list holds
        System.out.println("Chosen: " + window.getChosenYear());
        System.out.println("Items: " + window.getYearCount());
    }
}