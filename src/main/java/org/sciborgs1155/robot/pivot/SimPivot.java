package org.sciborgs1155.robot.pivot;

//import static edu.wpi.first.units.Units.MetersPerSecond;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import org.sciborgs1155.robot.Ports;

public class SimPivot implements PivotIO {

  private final SparkMax motor1 = new SparkMax(Ports.Shooter.MOTOR1, MotorType.kBrushless);
  private final SparkMax motor2 = new SparkMax(Ports.Shooter.MOTOR1, MotorType.kBrushless);

  public final RelativeEncoder encoder = motor1.getEncoder();
  
  double voltage = motor1.getBusVoltage();

  /*@Override
  public double velocity() {
    return encoder.getVelocity();
  }*/

  @Override
  public void setVoltage() {
    motor1.setVoltage(0);
    motor2.setVoltage(0);
  }

  @Override
  public double voltage() {
    return voltage;
  }

  @Override
  public double getAngle() {
    return motor1.getEncoder().getPosition();
  }
}
