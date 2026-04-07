package src;

import lejos.hardware.sensor.EV3UltrasonicSensor;
import lejos.hardware.motor.Motor;
import lejos.utility.Delay;
import lejos.hardware.port.SensorPort;
import lejos.hardware.lcd.LCD;
import lejos.hardware.Button;
import lejos.robotics.SampleProvider;

public class UltraS {

    public static void main(String[] args) {
        // Creating an instance of US sensor at port 2
        EV3UltrasonicSensor ultrasonicSensor = new EV3UltrasonicSensor(SensorPort.S2);
        
        // Get the distance sample provider
        SampleProvider distance = ultrasonicSensor.getDistanceMode();
        LCD.clear();

        float[] sample = new float[distance.sampleSize()];

         Motor.A.setSpeed(360); 
            Motor.B.setSpeed(360);
            Motor.A.forward();
            Motor.B.forward();
            Delay.msDelay(1000);
    
        // Keep displaying the distance, until user presses a button
        while (!Button.ESCAPE.isDown())
        {
            
            // Get the current distnce reading from the US sensor
            distance.fetchSample(sample, 0);
            
            // Display the distance on the LCD screen
            LCD.clear();
            LCD.drawString("Dist: " + sample[0] + " meters", 0, 0);

            // When an object is less than 30 centimeters away, slow down
            while (sample[0] < 0.3 && sample[0] > 0.1)
            {
                Motor.A.setSpeed(100);
                Motor.B.setSpeed(100);
                Motor.A.forward();
                Motor.B.forward();
            }
            // When an object is less than 10 centimeters away, stop
            if (sample[0] < 0.1){
                Motor.A.stop();  
                Motor.B.stop();
            }

            // Refresh display every 100 ms
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
        
        // Close US sensor
        ultrasonicSensor.close();
        Button.waitForAnyPress();
    }
}