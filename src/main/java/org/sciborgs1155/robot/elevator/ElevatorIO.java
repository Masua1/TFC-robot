package org.sciborgs1155.robot.elevator;

public interface ElevatorIO {
    public double velocity();
    public double position();
    public void setTargetVelocity();
    public void close();
}
