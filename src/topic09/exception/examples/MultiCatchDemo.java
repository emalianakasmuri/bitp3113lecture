package topic09.exception.examples;

/**
 * This class reads a value from an array of text and converts it to a number.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class MultiCatchDemo {

    /**
     * This method converts the text at a given position to an int and 
     * prints it with demonstration of multiple catch block.
     *
     * @param data  the array of text values
     * @param index the position to read
     */
    public void readNumber(String[] data, int index) {
    	
        try {
        	
            // May throw ArrayIndexOutOfBoundsException (bad index)
            String text = data[index];
            
            // May throw NumberFormatException (text is not a number)
            int value = Integer.parseInt(text);
            
            System.out.println("Value at " + index + " = " + value);
            
        } catch (ArrayIndexOutOfBoundsException e) {
        	
            // Specific handler 1
            System.out.println("Index " + index + " does not exist");
            
        } catch (NumberFormatException e) {
        	
            // Specific handler 2
            System.out.println("Not a number: " + data[index]);
            
        } catch (Exception e) {
        	
            // General handler LAST: catches anything the handlers above missed
            System.out.println("Unexpected problem: " + e);
        }
    }
}
