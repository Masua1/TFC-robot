package org.sciborgs1155.robot.pivot;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.config.EncoderConfig;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkMaxConfigAccessor;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.SimpleMotorFeedforward;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
//import edu.wpi.first.wpilibj2.command.RunCommand;
//import edu.wpi.first.units.LinearVelocityUnit;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import monologue.Logged;
import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.robot.Ports;

//import static edu.wpi.first.units.Units.Radians;
import static org.sciborgs1155.robot.pivot.PivotConstants.*;


public class Pivot extends SubsystemBase implements Logged, AutoCloseable {
  private final SparkMax topMotor = new SparkMax(Ports.Shooter.MOTOR1, MotorType.kBrushless);
  private final SparkMax bottomMotor = new SparkMax(Ports.Shooter.MOTOR2, MotorType.kBrushless);

  //private final RelativeEncoder encoder;

  public SparkBaseConfig config;
  public SparkMaxConfigAccessor accessor;

  public void TestingSomeStuff() { //TODO --> fill out the rest of the configs and make sure to both have a
    //HARDCODED consts
    //SOFTCODED methods to change select params --> only if it is useful!!

    //double POSITION_CONVERSION_FACTOR = 2; //arbitrarily set at the current moment --> you will need to eventually update to the value that is given by your gear ratio for the actual factor
    
    //you can additionally create a new method that has input parameters for the configuration of specific information
    //for different specific instances (like you just learned to do with functional interfaces with Charlie)

    //for method chaining -> it essentially means that you can set it up like a mini-hierarchy of methods like below and set everything all at once --> it makes things pretty convenient
    
    //INLINE METHOD
    config
      .closedLoop
        .pidf(0, 0, 0, 0); //this is more so for the in-built pid controller!! --> there may be other configs with "smart motion" or something to tweak the profiles. Feel free to explore this --> has less latency and is faster... tuning needs to be explored to see if its a good or viable option, however!
    config
      .encoder //ehh its slightly annoying that you can't chain all in one block (which is a kind of abomination i did with talons before but it still looks pretty good)
        .positionConversionFactor(POSITION_CONVERSION_FACTOR)
        .velocityConversionFactor(VELOCITY_CONVERSION_FACTOR); //something else that is also arbitrary
    
    // you can also pass the configurations around and even set the subconfigurations directly!
    ClosedLoopConfig loop = new ClosedLoopConfig(); 
    //I would personally have these inside a constants file to pull from, and use a method 
    //to accept different other configs // params to be turned into configs 
    //(which can be defined globally within the class as a field)

    loop.pidf(0, 0, 0, 0);

    EncoderConfig eConfig = new EncoderConfig();
    eConfig
      .positionConversionFactor(POSITION_CONVERSION_FACTOR)
      .velocityConversionFactor(VELOCITY_CONVERSION_FACTOR);

    config //I would actually prefer something that looks like this it separates each of the components out a little
      .apply(loop)
      .apply(eConfig);
  }
  
  private double targetVelocity = 0;

  RelativeEncoder encoder = topMotor.getEncoder();

  private final PIDController pid = new PIDController(kP + kG, kI, kD);
  private final SimpleMotorFeedforward ff = new SimpleMotorFeedforward(kS, kV);

  public Pivot(){
    SparkBaseConfig topConfig = new SparkMaxConfig();
    SparkBaseConfig bottomConfig = new SparkMaxConfig();

    topMotor.configure(topConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    bottomMotor.configure(
      bottomConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    
    bottomConfig = bottomConfig.follow(topMotor, false);

    topMotor.configure(topConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
    bottomMotor.configure(
      bottomConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);

    FaultLogger.register(topMotor);
    FaultLogger.register(bottomMotor);

    //encoder = topMotor.getEncoder();
  }
  
  public double getRadians(){
    return encoder.getPosition();
  }
  //public final double radians = encoder.getPosition(); //masua, please get back to me on what you are trying to do here? this is a little perplexing

 /* private void rest() {
    topMotor.set(RESTING_VOLTAGE);
    bottomMotor.set(RESTING_VOLTAGE);
  }*/

  public static Pivot create() {
    return new Pivot();
  }

  public void setTargetVelocity(double velocity){
    targetVelocity = velocity;
    pid.setSetpoint(velocity);
  }

  public void aim() {
    topMotor.set(currentV);
  }

  @Override
  public void close() throws Exception {
    /*topMotor.set(0);
    bottomMotor.set(0);*/
    topMotor.close();
    bottomMotor.close();
  }

 /* @Override
  public void periodic(){
    double currentV = encoder.getVelocity();

    double pidOut = pid.calculate(currentV);
    double ffOut = ff.calculate(targetVelocity);

    double output = pidOut + ffOut;

    output = Math.max(01, Math.min(1, output));

    topMotor.set(output);
  }*/

  public void setPID (double setpoint){
    pid.setSetpoint(setpoint);
  }

  public Command set(){
    return new InstantCommand(() -> setPID(targetVelocity));
  }

  double currentV = encoder.getVelocity();
  public double getVelocity() {
   // return encoder.getVelocity();
    return encoder.getVelocity();
  }
  //double pidOut = pid.calculate(currentV);
  public Command setSetpoint(double setpoint){
    //double currentV = encoder.getVelocity();

    //double pidOut = pid.calculate(currentV);
    double ffOut = ff.calculate(targetVelocity);
    
    return Commands.run(() -> pid.calculate(getVelocity()));
  }

  public double getTargetVelocity(){
    return targetVelocity;
  }
}
