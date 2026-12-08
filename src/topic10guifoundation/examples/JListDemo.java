package topic10guifoundation.examples;

/*
 * File name : JListDemo.java
 * Purpose   : A complete program that shows a JList of courses inside a
 *             JScrollPane, with multiple selection allowed.
 * Lecture   : Lecture 9 - GUI Programming in Java (Part 1): GUI Foundation
 * Component : Common Swing components - JList (full version of Figure 9.29)
 */

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

/**
 * This class represents a small window that lets the user pick one or more courses from 
 * a list.
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class JListDemo extends JFrame {

    /** Number of course rows shown before the list starts to scroll. */
    private static final int VISIBLE_ROWS = 3;
    
    /** How many times larger than its normal size the list is drawn. */
    private static final int SIZE_FACTOR = 3;

    /** Courses shown in the list. */
    private static final String[] COURSES = {
        "BITP3113 OOP", "BITP2213 Data Structures", "BITM2313 Database",
        "BITU1223 Statistics", "BITS1123 Computer Networks"
    };

    /** List of courses; the user may select more than one. */
    private JList<String> courseList;

    /**
     * Constructor
     * Builds the window with a caption at the top and the scrollable list in the centre.
     */
    public JListDemo() {
    	
        super("Course Registration");

        // The panel uses BorderLayout so the list can fill the CENTER region
        JPanel panel = new JPanel(new BorderLayout(5, 5));

        // A caption that tells the user what to do
        panel.add(new JLabel("Select your courses:"), BorderLayout.NORTH);

        // Step 1: create the list from an array of items
        courseList = new JList<>(COURSES);

        // Step 2: show 3 rows and allow many items to be selected
        courseList.setVisibleRowCount(VISIBLE_ROWS);
        courseList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        // Select the 1st and 3rd items at the start (index 0 and 2)
        courseList.setSelectedIndices(new int[] {0, 2});
        
        // Step 3: put the list in a scroll pane, so a long list can scroll
        JScrollPane listScroll = new JScrollPane(courseList);
        
        // Make the list 3 times its normal width and height:
        // read its preferred size, then set a new preferred size 3 times bigger
        Dimension normalSize = listScroll.getPreferredSize();
        listScroll.setPreferredSize(new Dimension(normalSize.width * SIZE_FACTOR,
                normalSize.height));

        // Step 4: add the SCROLL PANE, not the list, so a long list can scroll
        panel.add(listScroll, BorderLayout.CENTER);

        add(panel);
        
        // Size the window to fit the caption and three visible rows
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * This method returns the courses that are currently selected in the list.
     *
     * @return the selected courses, in list order
     */
    public List<String> getSelectedCourses() {
    	
        return courseList.getSelectedValuesList();
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
    	// Creating window
        JListDemo window = new JListDemo();
        window.setVisible(true);
        
        // Prints the courses selected at the start
        System.out.println("Selected: " + window.getSelectedCourses());
    }
}
