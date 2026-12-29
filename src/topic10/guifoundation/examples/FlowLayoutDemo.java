
package topic10.guifoundation.examples;

//layout manager
import java.awt.FlowLayout;   
import javax.swing.JButton;   
import javax.swing.JFrame;

/**
 * This class is a window whose content pane uses FlowLayout.
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class FlowLayoutDemo extends JFrame {

    /**
     * Builds the window and adds six buttons using FlowLayoutin a row, left to right,
     * and moves to a new row when there is no more space.
     */
    public FlowLayoutDemo() {
    	
        super("FlowLayout Demo");

        // Replace the default BorderLayout with FlowLayout:
        // centre alignment, 10 px horizontal gap, 15 px vertical gap
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));

        // Components are placed in the order they are added
        add(new JButton("One"));
        add(new JButton("Two"));
        add(new JButton("Three"));
        add(new JButton("Four"));
        add(new JButton("Five"));
        add(new JButton("Six"));

        // The window is narrow on purpose, so the buttons wrap to a second row
        setSize(320, 140);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    
    
}
