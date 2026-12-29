package topic10.guifoundation.examples;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextField;

/**
 * The class represents a registration-style form that places one example of each common 
 * component on a grid. The whole form sits inside a JScrollPane, so scroll bars appear
 * when the user makes the window smaller than the form.
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class ComponentShowcase extends JFrame {

    /** Items shown in the list (JList). */
    private static final String[] COURSES = {
        "BITP3113 OOP", "BITP2213 Data Structures", "BITM2313 Database", 
        "BITU1223 Statistics"
    };

    /** Items shown in the drop-down (JComboBox). */
    private static final String[] YEARS = {"Year 1", "Year 2", "Year 3", "Year 4"};

    /** Text field for the student's name. */
    private JTextField nameField;

    /** List of courses; more than one can be selected. */
    private JList<String> courseList;

    /** Drop-down list of years of study; only one can be chosen. */
    private JComboBox<String> yearBox;

    /** Check box for joining the coding club (on or off). */
    private JCheckBox clubCheck;

    /** Radio button for the morning session. */
    private JRadioButton morningRadio;

    /** Radio button for the evening session. */
    private JRadioButton eveningRadio;

    /** Slider for a satisfaction rating from 0 to 10. */
    private JSlider ratingSlider;

    /**
     * Constructor
     * 
     * Builds the window: a form panel inside a scroll pane, plus a button bar.
     */
    public ComponentShowcase() {
    	
        super("Common Swing Components");
        setLayout(new BorderLayout(5, 5));

        // CENTER: the form, wrapped in a JScrollPane so it can scroll
        JScrollPane formScroll = new JScrollPane(createForm());
        add(formScroll, BorderLayout.CENTER);

        // SOUTH: buttons in a right-aligned row
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(new JButton("Submit"));
        buttonPanel.add(new JButton("Reset"));
        add(buttonPanel, BorderLayout.SOUTH);

        // Size the window to fit the whole form exactly
        pack();
        
        // The default is already true; written here to show the method
        setResizable(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * This method creates the form of a two-column grid with a caption on the left and 
     * a component on the right.
     *
     * @return the form panel
     */
    private JPanel createForm() {
    	
        // 0 rows = "as many rows as needed"; 2 columns
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        
        // 10 px margin on every side
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // JLabel + JTextField: one line of text input
        form.add(new JLabel("Name:"));
        nameField = new JTextField("Aisyah", 15);
        form.add(nameField);

        // JComboBox: a drop-down list, choose ONE item
        form.add(new JLabel("Year of study:"));
        yearBox = new JComboBox<>(YEARS);
        
        // "Year 2" is chosen at the start
        yearBox.setSelectedIndex(1);
        form.add(yearBox);

        // JList inside its own JScrollPane: shows several items, can choose MANY
        form.add(new JLabel("Courses:"));
        courseList = new JList<>(COURSES);
        // Only 3 rows visible, so a scroll bar appears
        courseList.setVisibleRowCount(3);
        form.add(new JScrollPane(courseList));

        // JCheckBox: an independent on/off choice
        form.add(new JLabel("Extra activity:"));
        clubCheck = new JCheckBox("Join coding club", true);
        form.add(clubCheck);

        // JRadioButton + ButtonGroup: choose exactly ONE of the group
        form.add(new JLabel("Session:"));
        morningRadio = new JRadioButton("Morning", true);
        eveningRadio = new JRadioButton("Evening");
        // Makes the two buttons mutually exclusive
        ButtonGroup sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(eveningRadio);
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        radioPanel.add(morningRadio);
        radioPanel.add(eveningRadio);
        form.add(radioPanel);

        // JSlider: choose a number by dragging a knob (min 0, max 10, start 7)
        form.add(new JLabel("Rating (0-10):"));
        ratingSlider = new JSlider(0, 10, 7);
        ratingSlider.setMajorTickSpacing(5);
        ratingSlider.setMinorTickSpacing(1);
        ratingSlider.setPaintTicks(true);
        ratingSlider.setPaintLabels(true);
        form.add(ratingSlider);

        return form;
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
        ComponentShowcase window = new ComponentShowcase();
        window.setVisible(true);
        
        System.out.println("Component showcase displayed.");
    }
}
