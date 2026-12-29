package topic07.polymorphism.examples;

/**
 * This class serve as a utility class with overloaded max() methods.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class MathHelper {

    /**
     * Version 1: larger of two integers.
     * 
     * @param a first number
     * @param b second number
     * @return the larger value
     */
    public static int max(int a, int b) {
    	
        return (a > b) ? a : b;
    }

    /**
     * Version 2: different NUMBER of parameters.
     * 
     * @param a first number
     * @param b second number
     * @param c third number
     * @return the largest value
     */
    public static int max(int a, int b, int c) {
    	
    		// reuses version 1 twice
        return max(max(a, b), c);   
    }

    /**
     * Version 3: different TYPE of parameters.
     * 
     * @param a first number
     * @param b second number
     * @return the larger value
     */
    public static double max(double a, double b) {
    	
        return (a > b) ? a : b;
    }
}
