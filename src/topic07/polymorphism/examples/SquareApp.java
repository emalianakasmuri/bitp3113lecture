package topic07.polymorphism.examples;

/**
 * This class demonstrate the execution from class that implements interfaces.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */

public class SquareApp {
	
	 /**
     * Program entry point that tests Square.
     * @param args not used
     */
    public static void main(String[] args) {
    		
    		// Object instantiation
        Square square = new Square(2.0);
        
        // First drawing 
        square.draw();                
        square.resize(1.5);            
        square.draw();                 
        
        // An interface reference to the same object
        Drawable drawable = square;  
        
        // only Drawable methods can be called through drawable
        drawable.draw();                  
    }

}
