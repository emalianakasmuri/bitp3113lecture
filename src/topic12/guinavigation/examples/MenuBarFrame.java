package topic12.guinavigation.examples;


import java.awt.BorderLayout;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

/**
 * This class shows how a menu bar is built in three levels for a window.
 * 
 * @author Emaliana Kasmuri, FTMK UTeM
 * for BITP 3113 Object Oriented Programming
 */
public class MenuBarFrame extends JFrame {

	/** 
	 * Version number for Serializable classes; removes the Eclipse warning. 
	 */
	private static final long serialVersionUID = 1L;

	/** 
	 * Label in the centre that shows which menu item was chosen. 
	 */
	private JLabel statusLabel;

	/**
	 * Constructor
	 * 
	 * Builds the window, the menu bar and the status label.
	 */
	public MenuBarFrame() {

		// Set the frame property
		super("Notes App - Menu Bar");
		setSize(420, 220);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// The label shows the result of each menu choice
		statusLabel = new JLabel("Choose a menu item.", SwingConstants.CENTER);
		add(statusLabel, BorderLayout.CENTER);

		// One listener object is shared by every menu item
		MenuBarListener listener = new MenuBarListener(this, statusLabel);

		// Level 1: Define the menu bar (only one per window)
		JMenuBar menuBar = new JMenuBar();

		// Get menus
		JMenu fileMenu = getFileMenu(listener);
		JMenu viewMenu = getViewMenu(listener);
		JMenu helpMenu = getHelpMenu(listener);

		// Put the menus on the bar, from left to right
		menuBar.add(fileMenu);
		menuBar.add(viewMenu);
		menuBar.add(helpMenu);

		// Attach the bar to the window
		setJMenuBar(menuBar);
	}

	/**
	 * This method defines File menu and its item.
	 * 
	 * @return File menu
	 */
	private JMenu getFileMenu (MenuBarListener listener) {

		// Level 2: Define the "File" menu; Alt+F opens it (mnemonic)
		JMenu fileMenu = new JMenu("File");
		fileMenu.setMnemonic(KeyEvent.VK_F);

		// Level 3: menu items of the "File" menu
		JMenuItem newNoteItem = new JMenuItem("New Note");

		// Allow Ctrl+N without opening the menu (accelerator)
		newNoteItem.setAccelerator(KeyStroke.getKeyStroke(
				KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
		
		// Set action command 
		newNoteItem.setActionCommand("newNote");

		JMenuItem exitItem = new JMenuItem("Exit");
		exitItem.setActionCommand("exit");

		// Add menu items and separator to the menu
		// A separator draws a line between groups of items
		fileMenu.add(newNoteItem);
		fileMenu.addSeparator();
		fileMenu.add(exitItem);

		// Register menu item to listener
		// A menu item fires an ActionEvent
		newNoteItem.addActionListener(listener);
		exitItem.addActionListener(listener);

		return fileMenu;

	}

	/**
	 * This method defines View menu and its item.
	 * 
	 * @return View menu
	 */
	private JMenu getViewMenu (MenuBarListener listener) {

		// Level 2: the "View" menu with two screens to visit
		JMenu viewMenu = new JMenu("View");
		viewMenu.setMnemonic(KeyEvent.VK_V);

		// Level 3: Define menu items for the menu
		JMenuItem homeItem = new JMenuItem("Home");
		JMenuItem settingsItem = new JMenuItem("Settings");
		
		// Set action command
		homeItem.setActionCommand("home");
		settingsItem.setActionCommand("settings");

		// Add to menu items to menu
		viewMenu.add(homeItem);
		viewMenu.add(settingsItem);

		// Register to action listener
		homeItem.addActionListener(listener);
		settingsItem.addActionListener(listener);

		return viewMenu;
	}

	/**
	 * This method defines Help menu and its item.
	 * 
	 * @return Help menu
	 */
	private JMenu getHelpMenu (MenuBarListener listener) {

		// Level 2: the "Help" menu with one item
		JMenu helpMenu = new JMenu("Help");
		
		// Define menu item
		JMenuItem aboutItem = new JMenuItem("About");
		aboutItem.setActionCommand("about");
		
		// Register the menu item to listener
		aboutItem.addActionListener(listener);
		
		// Add menu item to the menu
		helpMenu.add(aboutItem);

		return helpMenu;
	}

}
