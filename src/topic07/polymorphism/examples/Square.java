package topic07.polymorphism.examples;

/**
 * This class demonstrate the implementation of two interfaces.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class Square implements Drawable, Resizable {

    /** 
     * Length of one side, in cm. 
     */
    private double side;

    /**
     * Constructor
     * @param side length of one side in cm
     */
    public Square(double side) {
    	
        this.side = side;
    }

    @Override   
    public void draw() {
    	
        // SYMBOL is inherited from Drawable, so it can be used directly
        System.out.println(SYMBOL + " Square with side " + side + " cm");
    }

    @Override   
    public void resize(double factor) {
    	
    		// the object decides HOW to resize itself
        side = side * factor;   
    }

   
}