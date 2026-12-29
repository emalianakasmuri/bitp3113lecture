package topic10.guifoundation.examples;


import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * This class represents a small contact form that demonstrate how two JPanels with 
 * different layout manager are nested inside the content pane of a JFrame. 
 * The window uses BorderLayout; a GridLayout panel holds
 * the form in CENTER and a FlowLayout panel holds the buttons in SOUTH.
 * 
 * @author Emaliana Kasmuri, FTMK, UTeM
 * for BITP 3113 Object Oriented Programming 
 */
public class ContactFrame extends JFrame implements ActionListener {

	/** Width of each text field, measured in columns (characters). */
	private static final int FIELD_COLUMNS = 15;

	/** Panel that holds the form captions and text fields (GridLayout). */
	private JPanel formPanel;

	/** Panel that holds the OK and Cancel buttons (FlowLayout). */
	private JPanel buttonPanel;

	private JButton btnSave, btnCancel;
	private JTextField txtName, txtEmail;

	/**
	 * Constructor
	 * 
	 * Builds the window and its two nested panels.
	 */
	public ContactFrame() {

		super("New Contact");

		// The content pane of a JFrame uses BorderLayout by default;
		// gaps of 5 px are added here to separate the two panels
		setLayout(new BorderLayout(5, 5));

		// Panel 1: layout manager given in the constructor (2 rows x 2 columns)
		formPanel = new JPanel(new GridLayout(2, 2, 5, 5));
		// margin around the form
		formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10)); 
		formPanel.add(new JLabel("Name:"));
		txtName = new JTextField(FIELD_COLUMNS);
		formPanel.add(txtName);
		formPanel.add(new JLabel("Email:"));
		txtEmail = new JTextField(FIELD_COLUMNS);
		formPanel.add(txtEmail);

		// Panel 2: no layout given, so it uses FlowLayout (centre aligned) by default
		buttonPanel = new JPanel();
		btnSave = new JButton("Save");
		btnCancel = new JButton("Cancel");

		// Add to panel
		buttonPanel.add(btnSave);
		buttonPanel.add(btnCancel);

		// Register JButton to listener and action command (message)
		btnSave.addActionListener(this);
		btnSave.setActionCommand("display");

		btnCancel.addActionListener(this);
		btnCancel.setActionCommand("cancel");


		// Each panel is added to the content pane as ONE component
		add(formPanel, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);

		// size the window to fit both panels
		pack();   
		// centre of the screen
		setLocationRelativeTo(null);              
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	/**
	 * This method returns the number of components inside the form panel.
	 *
	 * @return the component count of formPanel
	 */
	public int getFormComponentCount() {

		return formPanel.getComponentCount();
	}

	/**
	 * This method returns the number of components inside the button panel.
	 *
	 * @return the component count of buttonPanel
	 */
	public int getButtonComponentCount() {

		return buttonPanel.getComponentCount();
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		// Get the action command (message)
		String message = e.getActionCommand();

		// Determine the action based on the message
		if (message.equalsIgnoreCase("display")) {

			// Retrieve/extract value entered by user from the text field
			String name = txtName.getText();
			String email = txtEmail.getText();

			System.out.println(name + ", " + email);

			// Clear contact form
			txtName.setText("");
			txtEmail.setText("");

		} else if (message.equalsIgnoreCase("cancel")) {

			// Clear contact form
			txtName.setText("");
			txtEmail.setText("");


		}


	}

}













