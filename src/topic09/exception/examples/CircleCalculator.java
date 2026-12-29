package topic09.exception.examples;

/**
 * This class calculates the area of a circle only if the radius is positive; 
 * otherwise throws an exception.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class CircleCalculator {
	
	/**
     * Constructor to creates the object. 
     */
    public CircleCalculator() {
    	
        // Nothing to initialise
    }

    /**
     * This method calculates the area of a circle.
     *
     * @param radius the radius of the circle (in cm)
     * @return the area of the circle (in square cm)
     * @throws Exception if the radius is zero or negative
     */
    public double circleArea(double radius) throws Exception { // 1. Claim
        
        if (radius <= 0) {
        
            // 2. Throw: create an exception object with a helpful message
            throw new Exception("Radius must be positive, but was " + radius);
        }
        
        return Math.PI * radius * radius;
    }

}
