package topic10.guifoundation.examples;

import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;

/**
 * This class represents a small window with a caption and a volume slider from 0 to 100.
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class JSliderDemo extends JFrame {

    /** Lowest value on the slider. */
    private static final int MIN_VOLUME = 0;

    /** Highest value on the slider. */
    private static final int MAX_VOLUME = 100;

    /** Value of the slider when the window opens. */
    private static final int START_VOLUME = 50;

    /** Distance between the large, labelled ticks. */
    private static final int MAJOR_TICK = 25;

    /** Distance between the small ticks. */
    private static final int MINOR_TICK = 5;

    /** Slider used to choose a volume level. */
    private JSlider volumeSlider;

    /**
     * Constructor
     * 
     * Builds the window: a caption above the slider.
     */
    public JSliderDemo() {
    	
        super("Slider Demo");

        // BorderLayout: caption in NORTH, slider in CENTER
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        // 10 px margin on every side of the panel
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JLabel("Volume:"), BorderLayout.NORTH);

        // Step 1: create the slider with its orientation, minimum,
        // maximum and starting value
        volumeSlider = new JSlider(JSlider.HORIZONTAL, MIN_VOLUME, MAX_VOLUME, START_VOLUME);

        // Step 2: turn on tick marks and labels so the user can see the scale
        volumeSlider.setMajorTickSpacing(MAJOR_TICK);
        volumeSlider.setMinorTickSpacing(MINOR_TICK);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(true);

        // Step 3: add the slider to the container
        panel.add(volumeSlider, BorderLayout.CENTER);

        add(panel);
        // Size the window to fit the caption and the slider
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * This method returns the value the knob currently points to.
     *
     * @return the current volume, from 0 to 100
     */
    public int getVolume() {
    	
        return volumeSlider.getValue();
    }

    /**
     * This method moves the knob to a new value from code.
     *
     * @param volume the new volume, from 0 to 100
     */
    public void setVolume(int volume) {
    	
        volumeSlider.setValue(volume);
    }

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
        JSliderDemo window = new JSliderDemo();
        window.setVisible(true);
        System.out.println("Volume at the start: " + window.getVolume());

        // setValue() moves the knob; getValue() reads the new position
        window.setVolume(75);
        System.out.println("Volume after setVolume(75): " + window.getVolume());
    }
}