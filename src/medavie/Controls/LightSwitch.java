package medavie.Controls;

import java.awt.*;
import javax.swing.*;

public class LightSwitch extends JPanel {
	//Declare buttons globally since they are accessed by on/off function
    JLabel label = new JLabel("Light Switch");
	JRadioButton on = new JRadioButton("ON");
    JRadioButton off = new JRadioButton("OFF");

	public LightSwitch() {
		//Organizing GUI
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        //More GUI organizing, set button widths so they can be centred together
		Dimension buttonSize = new Dimension(50, 25);	
		on.setMaximumSize(buttonSize);		
		off.setMaximumSize(buttonSize);

		//More GUI organizing, centre all components
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        on.setAlignmentX(Component.CENTER_ALIGNMENT);
        off.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Group radio buttons together
        ButtonGroup group = new ButtonGroup();
        group.add(on);
        group.add(off);
        
        //Preset fan to OFF
        off.setSelected(true);

        //Add components to GUI
        add(label);
        add(Box.createVerticalStrut(15)); //Spacer
        add(on);
        add(off);
    }
	
	//Function to turn off component, used by yearly update
	public void turnOff() {
        off.setSelected(true);		
	}
}