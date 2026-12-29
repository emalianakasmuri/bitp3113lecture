
package topic09.exception.examples;

/**
 * This class process marks entry.
 */
public class MarkEntry {

    /**
     * This method checks and records one mark.
     *
     * @param mark the mark to record (0 to 100)
     * @throws InvalidMarkException a customized exception for processing
     * 		an invalid mark
     */
    public void recordMark(int mark) throws InvalidMarkException {
    	
        if (mark < 0 || mark > 100) {
        	
            // Throw customized exception type, with a clear message
            throw new InvalidMarkException("Mark " + mark + " is outside 0-100");
        }
        
        System.out.println("Mark " + mark + " recorded");
    }
}
