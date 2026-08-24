package medavie;

import java.awt.GridLayout;
import javax.swing.*;
import medavie.Controls.FanDial;
import medavie.Controls.LightSwitch;
import medavie.Controls.Thermostat;
import medavie.Internals.UpdateScheduler;

public class MainApplication extends JFrame {	

	public static void main(String[] args) {		
        new MainApplication();
	}
	
	public MainApplication() {
		//Set up GUI window
        setTitle("Smart Home Hub");
        setSize(700, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        //Initialize controls
        LightSwitch currLightSwitch = new LightSwitch();
        FanDial currFanDial = new FanDial();
        Thermostat currThermostat = new Thermostat();

		//Organizing GUI components
        setLayout(new GridLayout(1, 3));
        add(currLightSwitch);
        add(currFanDial);
        add(currThermostat);        

        //Display GUI
        setVisible(true);
        
        //Start function that keeps track of time for yearly update on January 1st 1:00am local time
        UpdateScheduler scheduler = new UpdateScheduler();
        scheduler.start(currLightSwitch, currFanDial, currThermostat);
    }
}
