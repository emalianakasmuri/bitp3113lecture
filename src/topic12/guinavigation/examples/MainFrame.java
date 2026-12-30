package topic12.guinavigation.examples;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * This class represents the main window for a multi-window navigation.
 * Its button opens a second window that shows an attendance report.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class MainFrame extends JFrame {

    /** 
     * Version number for Serializable classes; removes the Eclipse warning. 
     */
    private static final long serialVersionUID = 1L;

    /** 
     * Button that opens the second window. 
     */
    private JButton reportButton;

    /**
     * Builds the main window and registers the listener on its button.
     */
    public MainFrame() {
    	
    		// Set the frame properties
        super("Main Window");
        setSize(360, 400);
        setLayout(new FlowLayout());
        setLocationRelativeTo(null);
        
        // The main window ends the whole program when it closes
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Create a button to open the second window
        reportButton = new JButton("Attendance Report");
        add(new JLabel("Class: Section 1"));
        add(reportButton);

        // Register to a listener to open the second window
        reportButton.addActionListener(new OpenReportListener());
    }
}
