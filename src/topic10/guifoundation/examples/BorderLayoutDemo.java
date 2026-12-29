package topic10.guifoundation.examples;

//layout manager with five regions
import java.awt.BorderLayout;  
import javax.swing.JButton;
import javax.swing.JFrame;

/**
 * This class is a window that places one button in each BorderLayout region - NORTH, 
 * SOUTH, EAST, WEST and CENTER.
 */
public class BorderLayoutDemo extends JFrame {

    /**
     * Builds the window and fills the five regions.
     */
    public BorderLayoutDemo() {
    	
        super("BorderLayout Demo");

        // A JFrame content pane already uses BorderLayout. Setting it again
        // only adds gaps: 5 px horizontal, 5 px vertical.
        setLayout(new BorderLayout(5, 5));

        // The second argument of add() names the region
        add(new JButton("North"), BorderLayout.NORTH);
        add(new JButton("South"), BorderLayout.SOUTH);
        add(new JButton("East"), BorderLayout.EAST);
        add(new JButton("West"), BorderLayout.WEST);
        // CENTER takes all space left over
        add(new JButton("Center"), BorderLayout.CENTER);  

        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
        BorderLayoutDemo window = new BorderLayoutDemo();
        
        window.setVisible(true);
        
        System.out.println("BorderLayout demo displayed.");
    }
}
