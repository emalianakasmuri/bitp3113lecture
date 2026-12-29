
package topic07.polymorphism.examples;

/**
 * This class tests every overloaded version of MathHelper.max()
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class MathHelperApp {

    /**
     * Program entry point 
     * 
     * @param args not used
     */
    public static void main(String[] args) {
        
    		// The compiler chooses the version from the arguments (static binding)
    		// version 1
        System.out.println("max(4, 9)    = " + MathHelper.max(4, 9)); 
        
        // version 2
        System.out.println("max(4, 9, 7) = " + MathHelper.max(4, 9, 7));  
        
        // version 3
        System.out.println("max(2.5, 1.5)= " + MathHelper.max(2.5, 1.5));   
    }
}
