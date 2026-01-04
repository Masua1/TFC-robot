package org.sciborgs1155.robot.pivot;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.Encoder;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkAbsoluteEncoder;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;

import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.robot.Ports;

public class RealPivot implements PivotIO {
  private final SparkMax motor1 = new SparkMax(Ports.Pivot.MOTOR1, MotorType.kBrushless);
  private final SparkMax motor2 = new SparkMax(Ports.Pivot.MOTOR2, MotorType.kBrushless);

  private final SparkAbsoluteEncoder encoder = motor1.getAbsoluteEncoder();

  // private final RelativeEncoder encoder = motor1.getEncoder();

  /*@Override
  public double velocity() {
    return motor1.getEncoder().getPosition();
  }*/

  public RealPivot(){
    SparkBaseConfig topConfig = new SparkMaxConfig();
    SparkBaseConfig bottomConfig = new SparkMaxConfig();

    motor1.configure(topConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    motor2.configure(bottomConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

    bottomConfig = bottomConfig.follow(motor1, true);

    motor1.configure(topConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
    motor2.configure(bottomConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);

    FaultLogger.register(motor1);
    FaultLogger.register(motor2);
  }

  @Override
  public double voltage() {
    return motor1.getBusVoltage();
  }

  @Override
  public void setVoltage() {
    motor1.set(0.5);
    motor2.set(0.5);
  }

  @Override
  public double getAngle() {
    return motor1.getEncoder().getPosition();
  }
}
