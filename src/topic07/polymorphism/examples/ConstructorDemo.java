package topic07.polymorphism.examples;

/**
 * This class tests the overloaded constructors and methods of Rectangle
 */
public class ConstructorDemo {

	/**
	 * Program entry point.
	 * @param args not used
	 */
	public static void main(String[] args) {

		// The compiler picks the constructor whose parameter list matches the 
		// arguments
		// Constructor 1
		Rectangle r1 = new Rectangle("Blue", 2.0, 4.0);   

		// Constructor 2
		Rectangle r2 = new Rectangle("Green", 3.0);       

		// Constructor 3
		Rectangle r3 = new Rectangle();                   
		r1.draw();
		r2.draw();
		r3.draw();
		
		// one-argument resize(): 4.0 x 8.0
		r1.resize(2.0);         
		r1.draw();
		
		// two-argument resize(): 6.0 x 4.0
		r1.resize(1.5, 0.5);     
		r1.draw();
	}
}
