
package topic09.exception.examples;

/**
 * This class represent a customized exception for processing an invalid marks.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class InvalidMarkException extends Exception {

	/** 
	 * Version number for serialisation because Exception is Serializable. 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor
	 * 
	 * Creates the exception with a description.
	 *
	 * @param message explains what went wrong
	 */
	public InvalidMarkException(String message) {

		// store the message in the Exception superclass
		super(message);   
	}
}
