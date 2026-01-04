package org.sciborgs1155.robot.shooter;

public class NoShooter implements ShooterIO {

  @Override
  public void close() throws Exception {}

  @Override
  public double velocity() {
    return 0;
  }

  @Override
  public double voltage() {
    return 0;
  }

  @Override
  public void setVoltage(double voltage) {}
}
