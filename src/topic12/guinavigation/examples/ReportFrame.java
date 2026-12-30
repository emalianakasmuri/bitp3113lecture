/*
 * File      : ReportFrame.java
 * Purpose   : The second window. It receives the report data through its
 *             constructor and closes itself without ending the program.
 * Topic     : 12 - GUI Navigation (Teaching plan Lecture 10, Subtopic 2)
 * Component : Example 12.4 (Two Windows) - second GUI class
 */
package topic12.guinavigation.examples;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * This class represents the second window. It receives the report data through 
 * its constructor and closes itself without ending the program.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class ReportFrame extends JFrame {

    /** 
     * Version number for Serializable classes; removes the Eclipse warning. 
     */
    private static final long serialVersionUID = 1L;

    /** Button that closes this window only. */
    private JButton closeButton;

    /**
     * Constructor 
     * 
     * Builds the report window from the data passed in.
     *
     * @param reportDate   the date of the report, e.g. "17 Dec 2026"
     * @param presentCount the number of students present on that date
     * @param classSize    the number of students in the class
     */
    public ReportFrame(String reportDate, int presentCount, int classSize) {
        
    		// Set the frame properties
    		super("Attendance Report");
        setSize(300, 170);
        // DISPOSE_ON_CLOSE: the X button closes this window only
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Attendance as a percentage of the class size
        double percentage = presentCount * 100.0 / classSize;

        // Show the data received through the constructor
        JPanel dataPanel = new JPanel(new GridLayout(3, 2));
        dataPanel.add(new JLabel("  Date:"));
        dataPanel.add(new JLabel(reportDate));
        dataPanel.add(new JLabel("  Present:"));
        dataPanel.add(new JLabel(presentCount + " of " + classSize));
        dataPanel.add(new JLabel("  Attendance:"));
        dataPanel.add(new JLabel(String.format("%.1f%%", percentage)));
        add(dataPanel, BorderLayout.CENTER);

        // The Close button does the same job as the X button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        closeButton = new JButton("Close");
        
        // "this" is the report window; the listener needs it to dispose it
        closeButton.addActionListener(new CloseWindowListener(this));
        
        buttonPanel.add(closeButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
