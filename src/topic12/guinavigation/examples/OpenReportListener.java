package topic12.guinavigation.examples;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * This class is a listener class that opens the second window and passes data 
 * to it through its constructor.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class OpenReportListener implements ActionListener {

    /** 
     * Date of the report (sample data for this example). 
     */
    private static final String REPORT_DATE = "17 Dec 2026";

    /** 
     * Number of students present on that date (sample data). 
     */
    private static final int PRESENT_COUNT = 42;

    /** 
     * Number of students in the class (sample data). 
     */
    private static final int CLASS_SIZE = 48;

    /**
     * Creates the report window, passes the data in and shows it.
     *
     * @param e the event object created by the button
     */
    @Override
    public void actionPerformed(ActionEvent e) {
    	
        // Display second frame and pass the data
        ReportFrame reportFrame = new ReportFrame(REPORT_DATE, PRESENT_COUNT, 
        		CLASS_SIZE);
        reportFrame.setVisible(true);
    }
}
