package org.sciborgs1155.robot.shooter;

import static org.sciborgs1155.robot.shooter.ShooterConstants.*;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.SimpleMotorFeedforward;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import monologue.Logged;
import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.robot.Ports;

public class Shooter extends SubsystemBase implements Logged, AutoCloseable {
  private final SparkMax topMotor = new SparkMax(Ports.Shooter.MOTOR1, MotorType.kBrushless);
  private final SparkMax bottomMotor = new SparkMax(Ports.Shooter.MOTOR2, MotorType.kBrushless);
  private final RelativeEncoder encoder;

  /*   private static final double kS = 0.2;
  private static final double kV = 0.00015;
  private static final double kP = 0.12;*/

  private final PIDController pid = new PIDController(kP, kI, kD);
  private final SimpleMotorFeedforward ff = new SimpleMotorFeedforward(kS, kV);

  private double targetVelocity = 0;

  private static final double SHOOTING_VOLTAGE = 1;
  //private static final double RESTING_VOLTAGE = 0.2;

  public Shooter() {
    // SparkMaxConfig globalConfig = new SparkMaxConfig();
    SparkBaseConfig topConfig = new SparkMaxConfig();
    SparkBaseConfig bottomConfig = new SparkMaxConfig();

    topMotor.configure(topConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    bottomMotor.configure(
        bottomConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

    bottomConfig = bottomConfig.follow(topMotor, true);

    topMotor.configure(topConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
    bottomMotor.configure(
        bottomConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);

    FaultLogger.register(topMotor);
    FaultLogger.register(bottomMotor);

    // motor1Config.apply(globalConfig).follow(Ports.Shooter.MOTOR1);
    // motor2Config.apply(globalConfig).follow(Ports.Shooter.MOTOR2);
    encoder = topMotor.getEncoder();
  }

  public static Shooter create() {
    return new Shooter();
  }

  public void setTargetVelocity(double velocity) {
    targetVelocity = velocity;
    pid.setSetpoint(velocity);
  }

  public void shoot() {
    topMotor.set(SHOOTING_VOLTAGE);
  }

  /*private void rest() {
    topMotor.set(RESTING_VOLTAGE);
  }

  private void shoot(double SHOOTING_VOLTAGE){
      motor1.set(SHOOTING_VOLTAGE);
      motor2.set(-1 * SHOOTING_VOLTAGE);
  }*/

  @Override
  public void close() throws Exception {
    // motor1.set(0);
    // motor2.set(0);
    topMotor.close();
    bottomMotor.close();
  }

  @Override
  public void periodic() {
    double currentV = encoder.getVelocity();

    double pidOut = pid.calculate(currentV);
    double ffOut = ff.calculate(targetVelocity);

    double output = pidOut + ffOut;

    output = Math.max(-1, Math.min(1, output));

    topMotor.set(output);
  }

  public double getVelocity() {
    return encoder.getVelocity();
  }

  public double getTargetVelocity() {
    return targetVelocity;
  }
}
