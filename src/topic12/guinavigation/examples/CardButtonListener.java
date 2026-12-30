package topic12.guinavigation.examples;

import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JPanel;

/**
 * This class process switches between screens. Each button stores the 
 * destination card name as its  action command.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class CardButtonListener implements ActionListener {

    /** 
     * The layout manager that switches the visible card. 
     */
    private CardLayout cardLayout;

    /** 
     * The panel that holds the cards; show() needs this container. 
     */
    private JPanel screenPanel;

    /**
     * Constructor
     * 
     * Stores the layout manager and the container it manages.
     *
     * @param cardLayout  the CardLayout of screenPanel
     * @param screenPanel the panel that holds all screens
     */
    public CardButtonListener(CardLayout cardLayout, JPanel screenPanel) {
    	
        this.cardLayout = cardLayout;
        this.screenPanel = screenPanel;
    }

    /**
     * This method shows the screen named in the action command of the clicked 
     * button.
     *
     * @param e the event object created by the button
     */
    @Override
    public void actionPerformed(ActionEvent e) {
    	
        // The destination was stored with setActionCommand()
        String destination = e.getActionCommand();

        // show(container, name) brings the named card to the front
        cardLayout.show(screenPanel, destination);
        System.out.println("Now showing: " + destination);
    }
}
