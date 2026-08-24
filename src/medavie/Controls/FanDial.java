package medavie.Controls;

import java.awt.*;
import javax.swing.*;

public class FanDial extends JPanel {
	//Declare global variables
    JSlider slider = new JSlider(0, 2, 0);

	public FanDial() {		
		//Organizing GUI
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));		
		setBorder(BorderFactory.createMatteBorder(
			    0,  // top
			    1,  // left
			    0,  // bottom
			    1,  // right
			    Color.GRAY
		));
		
		//Create title and configure slider
        JLabel label = new JLabel("Fan");
        slider.setMajorTickSpacing(1);
        slider.setMinorTickSpacing(1);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);

        //More GUI organizing
        label.setAlignmentX(Component.CENTER_ALIGNMENT);   

        //Add components to GUI
        add(label);
        add(Box.createVerticalStrut(15)); //Spacer
        add(slider);
    }
	
	//Function to turn off component, used by yearly update
	public void turnOff() {
		slider.setValue(0);	
	}
}