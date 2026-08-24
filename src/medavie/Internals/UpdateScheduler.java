package medavie.Internals;

import java.time.*;
import java.util.concurrent.*;

import medavie.Controls.FanDial;
import medavie.Controls.LightSwitch;
import medavie.Controls.Thermostat;

public class UpdateScheduler {

	//Initialize scheduler
    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();

    //Public wrapper method, called by main of MainApplication
    public void start(LightSwitch currLightSwitch, FanDial currFanDial, Thermostat currThermostat) {
        scheduleNextRun(currLightSwitch, currFanDial, currThermostat);
    }

    //Function that builds the scheduler to run the update at the appropriate time
    private void scheduleNextRun(LightSwitch currLightSwitch, FanDial currFanDial, Thermostat currThermostat) {
    	//Current time
        ZonedDateTime now = ZonedDateTime.now();
        //Desired run time
        ZonedDateTime nextRun = ZonedDateTime.of(
                LocalDate.of(now.getYear() + 1, 1, 1),
                LocalTime.of(1, 0),
                ZoneId.systemDefault()
        );

        //Time until update should run
        long delay = Duration.between(now, nextRun).toMillis();

        //Schedule update function to run after delay
        scheduler.schedule(() -> {
            runUpdate(currLightSwitch, currFanDial, currThermostat);
            // After update, reschedule for January 1st of the following year
            scheduleNextRun(currLightSwitch, currFanDial, currThermostat);
        }, delay, TimeUnit.MILLISECONDS);
    }

    //Function that turns off all controls and runs update
    private void runUpdate(LightSwitch currLightSwitch, FanDial currFanDial, Thermostat currThermostat) {
        currLightSwitch.turnOff();
        currFanDial.turnOff();
        currThermostat.turnOff();
        //DO UPDATE
    }
}
