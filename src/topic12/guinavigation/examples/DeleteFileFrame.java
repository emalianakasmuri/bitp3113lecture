/*
 * File      : DeleteFileFrame.java
 * Purpose   : A window whose Delete File button asks for confirmation in a
 *             JOptionPane dialog before the (simulated) file is deleted.
 * Topic     : 12 - GUI Navigation (Teaching plan Lecture 10, Subtopic 2)
 * Component : Example 12.5 (Confirm Dialog) - GUI class
 */
package topic12.guinavigation.examples;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * This class a window whose Delete File button asks for confirmation in a 
 * JOptionPane dialog before the (simulated) file is deleted.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class DeleteFileFrame extends JFrame {

    /** 
     * Version number for Serializable classes; removes the Eclipse warning. 
     */
    private static final long serialVersionUID = 1L;

    /** 
     * Label that shows the selected file. 
     */
    private JLabel fileLabel;

    /** 
     * Button that starts the delete step. 
     */
    private JButton deleteButton;

    /**
     * Constructor
     * 
     * Builds the window and registers the listener on the button.
     */
    public DeleteFileFrame() {
    	
    		// Set frame propserties
        super("Delete File");
        setSize(400, 170);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create and place label
        fileLabel = new JLabel("Selected file: notes.txt (12 KB)", 
        		SwingConstants.CENTER);
        add(fileLabel, BorderLayout.CENTER);
        
        // Create button
        deleteButton = new JButton("Delete File");
        
        // Register to listener
        deleteButton.addActionListener(new DeleteFileListener(this, fileLabel));
        
        // Add button to the panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
