package topic07.polymorphism.examples;

/**
 * This interface serve as a contract implements it promises to provide resize().
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public interface Resizable {

    /**
     * Changes the size of the object.
     * @param factor scale factor, e.g. 2.0 doubles the size
     */
    public void resize(double factor);
}