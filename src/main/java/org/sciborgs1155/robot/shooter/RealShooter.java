package org.sciborgs1155.robot.shooter;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;

import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.robot.Ports;

public class RealShooter implements ShooterIO {
  private final SparkMax motor1;
  private final SparkMax motor2;

  private final RelativeEncoder encoder;

  public RealShooter(){
    motor1 = new SparkMax(Ports.Shooter.MOTOR1, MotorType.kBrushless);
    motor2 = new SparkMax(Ports.Shooter.MOTOR1, MotorType.kBrushless);
    encoder = motor1.getEncoder();

    SparkBaseConfig topConfig = new SparkMaxConfig();
    SparkBaseConfig bottomConfig = new SparkMaxConfig();

    motor1.configure(topConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    motor2.configure(bottomConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

    bottomConfig.follow(motor1, true);

    motor1.configure(topConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
    motor2.configure(bottomConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);

    FaultLogger.register(motor1);
    FaultLogger.register(motor2);
  }

  @Override
  public void close() throws Exception {
    motor1.close();
    motor2.close();
  }

  @Override
  public double velocity() {
    return encoder.getVelocity();
  }

  @Override
  public double voltage() {
    return motor1.getBusVoltage();
  }

  @Override
  public void setVoltage(double voltage) {
    motor1.set(voltage);
  }
}
