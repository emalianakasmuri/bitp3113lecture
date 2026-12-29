package topic07.polymorphism.examples;

/**
 * This class signs the Drawable contract, so it must override draw().
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class Circle implements Drawable {

    /** 
     * Radius of the circle, in cm. 
     */
    private double radius;

    /**
     * Creates a circle.
     * @param radius radius in cm
     */
    public Circle(double radius) {
        this.radius = radius;
    }

    @Override   
    public void draw() {
    	
        System.out.println(SYMBOL + " Circle with radius " + radius + " cm");
    }
}
