package br.com.porter.calculator.view;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

import br.com.porter.calculator.model.Memory;
import br.com.porter.calculator.model.MemoryObserver;

@SuppressWarnings("serial")
public class Display extends JPanel implements MemoryObserver {
	private final Color BG = new Color(46, 49, 50);
	private final JLabel label;
	
	public Display() {
		Memory.getInstance().addObserver(this);
		
		setBackground(BG);
		label = new JLabel(Memory.getInstance().getCurrentText());
		label.setForeground(Color.WHITE);
		label.setFont(new Font("courier", Font.PLAIN, 50));
//		label.setFont(new Font("courier", Font.PLAIN, 30));
		
		setLayout(new FlowLayout(FlowLayout.RIGHT));
//		setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 25));
		
		add(label);
	}

	public void valueChanged(String newValue) {
		label.setText(newValue);
	}
}
