package topic07.polymorphism.examples;

/**
 * This class demonstrating runtime polymorphism through overridden methods.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class DrawingDemo {

    /**
     * Program entry point.
     * 
     * @param args not used
     */
    public static void main(String[] args) {
    	
        // Upcasting each element is a Drawable reference to a different 
    		// kind of object
        Drawable[] items = { new Square(2.0), new Circle(1.5) };

        for (Drawable item : items) {
        	
            // Dynamic binding: the JVM runs Square's or Circle's draw() 
        		// at runtime
            item.draw();
        }
    }
}
