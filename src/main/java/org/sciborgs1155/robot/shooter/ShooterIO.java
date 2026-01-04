package org.sciborgs1155.robot.shooter;

public interface ShooterIO extends AutoCloseable {
  public double velocity();

  public double voltage();

  public void setVoltage(double voltage);
}
