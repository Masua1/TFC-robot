package org.sciborgs1155.robot.elevator;

//import org.sciborgs1155.robot.elevator.ElevatorConstants.*;
import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.math.controller.PIDController;

public class RealElevator implements ElevatorIO{
    private final SparkMax motor = new SparkMax(0, null);
    private final PIDController pid = new PIDController(0, 0, 0);
    private final AbsoluteEncoder encoder = new AbsoluteEncoder() {

        @Override
        public double getPosition() {
            return encoder.getPosition();
        }

        @Override
        public double getVelocity() {
            return encoder.getVelocity();
        }
        
    };
    
    double currentV = encoder.getVelocity();
    double position = encoder.getPosition();

    @Override
    public double velocity() {
        return currentV;
    }

    @Override
    public double position() {
        return position;
    }

    @Override
    public void setTargetVelocity() {
        pid.setSetpoint(ElevatorConstants.TARGET_VELOCITY);
    }

    @Override
    public void close() {
        motor.close();
    }
}
