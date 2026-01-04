package org.sciborgs1155.robot.pivot;

public class NoPivot implements PivotIO {

  @Override
  public double getAngle() {
    return 0;
  }

  @Override
  public double voltage() {
    return 0;
  }

  @Override
  public void setVoltage() {}
}
