package medavie.Controls;

import java.awt.*;
import javax.swing.*;

public class Thermostat extends JPanel {
	//Declare global variables
	private Double currentTemp = 20.0;
    private JLabel valueLabel = new JLabel(currentTemp.toString(), SwingConstants.CENTER);

    //Declare buttons globally since they are accessed by on/off function
    JButton minusButton = new JButton("-");
    JButton plusButton = new JButton("+");
    JCheckBox off = new JCheckBox("OFF");

	public Thermostat() {
		//Organizing GUI
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));	

		//Create title and buttons
        JLabel label = new JLabel("Thermostat");

        //Connect buttons to functions
        plusButton.addActionListener(e -> increaseValue());
        minusButton.addActionListener(e -> decreaseValue());
        off.addActionListener(e -> onOffSwitch());
        
        //Group buttons together visually
        JPanel buttonPanel = new JPanel();        
        buttonPanel.add(minusButton, BorderLayout.WEST);
        buttonPanel.add(valueLabel, BorderLayout.CENTER);
        buttonPanel.add(plusButton, BorderLayout.EAST);
        buttonPanel.setMaximumSize(new Dimension(300, 40));

        //More GUI organizing
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);   
        off.setAlignmentX(Component.CENTER_ALIGNMENT);        

        //Add components to GUI
        add(label);
        add(Box.createVerticalStrut(15)); //Spacer
        add(buttonPanel);
        add(off);
    }

	
	//Function for the + button
	private void increaseValue() {
		if (currentTemp < 30) {
			currentTemp = currentTemp + 0.5;
		    valueLabel.setText(String.valueOf(currentTemp));
		}
	}

	//Function for the - button
	private void decreaseValue() {
		if (currentTemp > 10) {
			currentTemp = currentTemp - 0.5;
		    valueLabel.setText(String.valueOf(currentTemp));
		}
	}
	
	//Function for off button, disables other buttons if true
	private void onOffSwitch() {
		if (off.isSelected()) {
			minusButton.setEnabled(false);
			plusButton.setEnabled(false);
		} else {
			minusButton.setEnabled(true);
			plusButton.setEnabled(true);			
		}
	}
	
	//Function to turn off component, used by yearly update
	public void turnOff() {
		off.setSelected(true);
		onOffSwitch();
	}
}