package org.sciborgs1155.robot.elevator;

public class NoElevator implements ElevatorIO{

    @Override
    public double velocity() {
        return 0;
    }

    @Override
    public double position() {
       return 0;
    }

    @Override
    public void setTargetVelocity() {}

    @Override
    public void close() {}

}
