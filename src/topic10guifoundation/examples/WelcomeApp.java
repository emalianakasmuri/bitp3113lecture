/*
 * File name : WelcomeApp.java
 * Purpose   : Driver class that creates a WelcomeWindow object and shows it.
 * Lecture   : Lecture 9 - GUI Programming in Java (Part 1): GUI Foundation
 * Component : Example 9.3 (Window object - containers and containment)
 */
package topic10guifoundation.examples;

/**
 * This class represent a start program. It keeps main() method separate from the 
 * WelcomeWindow.
 * 
 *  @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class WelcomeApp {

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
    	
        // Create an object of the custom window class
        WelcomeWindow window = new WelcomeWindow("Welcome");

        // Show it; setVisible() is inherited from JFrame
        window.setVisible(true);

        System.out.println("WelcomeWindow is visible: " + window.isVisible());
    }
}
