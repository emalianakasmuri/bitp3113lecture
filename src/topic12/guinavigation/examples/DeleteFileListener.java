package topic12.guinavigation.examples;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * This listener class asks for confirmation before a step that cannot be undone.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class DeleteFileListener implements ActionListener {

    /** 
     * The parent window; the dialog appears in front of it. 
     */
    private JFrame parent;

    /** 
     * Label that shows the selected file. 
     */
    private JLabel fileLabel;

    /**
     * Constructor 
     * 
     * Stores the references that the handler needs.
     *
     * @param parent    the window that owns the dialog
     * @param fileLabel the label that shows the selected file
     */
    public DeleteFileListener(JFrame parent, JLabel fileLabel) {
    	
        this.parent = parent;
        this.fileLabel = fileLabel;
    }

    /**
     * This method process the Delete button behavior.
     * 
     * @param e the event object created by the button
     */
    @Override
    public void actionPerformed(ActionEvent e) {
    	
        // Create a dialog to confirm user's decision
        int answer = JOptionPane.showConfirmDialog(parent,
                "Delete this file?", "Confirm", JOptionPane.YES_NO_OPTION);

        // Process the user's decision
        if (answer == JOptionPane.YES_OPTION) {
        	
            fileLabel.setText("File deleted.");
            // A message dialog gives feedback after the action
            JOptionPane.showMessageDialog(parent, "notes.txt has been deleted.");
        
        } else {
        	
            fileLabel.setText("File kept: notes.txt (12 KB)");
        }
    }
}
