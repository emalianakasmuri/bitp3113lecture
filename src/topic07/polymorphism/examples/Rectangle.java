package topic07.polymorphism.examples;

/**
 * The class represents a rectangle that can be  drawn and resized.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class Rectangle implements Drawable, Resizable {

	/** 
	 * Fill colour of the rectangle, e.g. "Blue". 
	 */
	private String colour;

	/** 
	 * Width of the rectangle, in cm. 
	 */
	private double width;

	/** 
	 * Height of the rectangle, in cm. 
	 */
	private double height;

	/**
	 * Constructor 1: full details. The other constructors chain to this one.
	 * 
	 * @param colour fill colour, e.g. "Blue"
	 * @param width  width in cm
	 * @param height height in cm
	 */
	public Rectangle(String colour, double width, double height) {

		this.colour = colour;
		this.width = width;
		this.height = height;
	}

	/**
	 * Constructor 2 (overloaded): a square, so width and height are equal.
	 * 
	 * @param colour fill colour
	 * @param side   length of each side in cm
	 */
	public Rectangle(String colour, double side) {

		// constructor chaining to constructor 1
		this(colour, side, side);       
	}

	/**
	 * Constructor 3 (overloaded): a default 1 cm x 1 cm white rectangle.
	 */
	public Rectangle() {

		// constructor chaining to constructor 1
		this("White", 1.0, 1.0);        
	}


	@Override   
	public void draw() {

		System.out.println(SYMBOL + " " + colour + " rectangle " + width 
				+ " x " + height + " cm");
	}

	@Override   
	public void resize(double factor) {

		// calls the overloaded version below
		resize(factor, factor);         
	}

	/**
	 * Overloading: a second resize() with a different number of parameters.
	 * 
	 * @param widthFactor  scale factor for the width
	 * @param heightFactor scale factor for the height
	 */
	public void resize(double widthFactor, double heightFactor) {

		width = width * widthFactor;
		height = height * heightFactor;
	}
}
