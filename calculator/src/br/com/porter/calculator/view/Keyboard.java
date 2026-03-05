package br.com.porter.calculator.view;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

import br.com.porter.calculator.model.Memory;

@SuppressWarnings("serial")
public class Keyboard extends JPanel implements ActionListener {
	private final Color COLOR_DARK_GRAY = new Color(68, 69, 68);
	private final Color COLOR_LIGHT_GRAY = new Color(97, 100, 99);
	private final Color COLOR_ORANGE = new Color(239, 157, 79);

	public Keyboard() {
		GridBagLayout layout = new GridBagLayout();
		GridBagConstraints constraints = new GridBagConstraints();

		setLayout(layout);
		
		constraints.weightx = 1;
		constraints.weighty = 1;
		constraints.fill = GridBagConstraints.BOTH;

		// Line 1
		addButton("AC", COLOR_DARK_GRAY, constraints, 0, 0, 2);
		addButton("±", COLOR_DARK_GRAY, constraints, 2, 0);
		addButton("/", COLOR_ORANGE, constraints, 3, 0);

		// Line 2
		addButton("7", COLOR_LIGHT_GRAY, constraints, 0, 1);
		addButton("8", COLOR_LIGHT_GRAY, constraints, 1, 1);
		addButton("9", COLOR_LIGHT_GRAY, constraints, 2, 1);
		addButton("*", COLOR_ORANGE, constraints, 3, 1);

		// Line 3
		addButton("4", COLOR_LIGHT_GRAY, constraints, 0, 2);
		addButton("5", COLOR_LIGHT_GRAY, constraints, 1, 2);
		addButton("6", COLOR_LIGHT_GRAY, constraints, 2, 2);
		addButton("-", COLOR_ORANGE, constraints, 3, 2);

		// Line 4
		addButton("1", COLOR_LIGHT_GRAY, constraints, 0, 3);
		addButton("2", COLOR_LIGHT_GRAY, constraints, 1, 3);
		addButton("3", COLOR_LIGHT_GRAY, constraints, 2, 3);
		addButton("+", COLOR_ORANGE, constraints, 3, 3);

		// Line 5
		addButton("0", COLOR_LIGHT_GRAY, constraints, 0, 4, 2);
		addButton(",", COLOR_LIGHT_GRAY, constraints, 2, 4);
		addButton("=", COLOR_ORANGE, constraints, 3, 4);
	}

	private void addButton(String text, Color color, GridBagConstraints constraints, int x, int y, int width) {
		constraints.gridx = x;
		constraints.gridy = y;
		constraints.gridwidth = width;
		Button button = new Button(text, color);
		button.addActionListener(this);
		add(button, constraints);
	}
	
	private void addButton(String text, Color color, GridBagConstraints constraints, int x, int y) {
		addButton(text, color, constraints, x, y, 1);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() instanceof JButton) {
			JButton button = (JButton) e.getSource();
			Memory.getInstance().processCommand(button.getText());
		}
	}
	
}
