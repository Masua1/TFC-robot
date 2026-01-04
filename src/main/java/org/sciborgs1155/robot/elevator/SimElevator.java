package org.sciborgs1155.robot.elevator;

import com.revrobotics.sim.SparkMaxSim;
import org.sciborgs1155.robot.elevator.ElevatorConstants.*;
//import org.sciborgs1155.robot.elevator.ElevatorConstants.TARGET_VELOCITY;

import edu.wpi.first.wpilibj.simulation.ElevatorSim;
import edu.wpi.first.wpilibj.simulation.EncoderSim;

public class SimElevator implements ElevatorIO, AutoCloseable{
    private final ElevatorSim elevator = new ElevatorSim(null, null, 0, 0, false, 0, null);
    private final SparkMaxSim motor = new SparkMaxSim(null, null);
    private final EncoderSim encoder = new EncoderSim(null);

    @Override
    public double velocity() {
        return encoder.getRate();
    }

    @Override
    public double position() {
        return motor.getPosition();
    }

    @Override
    public void setTargetVelocity() {
        motor.setVelocity(ElevatorConstants.TARGET_VELOCITY);
    }

    @Override
    public void close() {}

}
