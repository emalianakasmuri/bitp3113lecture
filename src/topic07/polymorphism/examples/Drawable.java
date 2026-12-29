package topic07.polymorphism.examples;


/**
 * This interface provides contract that promises to provide draw().
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public interface Drawable {

    /** 
     * Symbol printed in front of every drawing. Automatically public static 
     * final. 
     */
    public static char SYMBOL = '*';

    /**
     * Draws the object as text on the console.
     * Automatically public abstract, so implementing classes must override it.
     */
    public void draw();
}
