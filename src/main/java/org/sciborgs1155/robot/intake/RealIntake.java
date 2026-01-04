package org.sciborgs1155.robot.intake;

import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.robot.Ports;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.DigitalInput;

public class RealIntake implements IntakeIO, AutoCloseable{
    private final SparkMax leftMotor;
    private final SparkMax rightMotor;
    private final DigitalInput beambreak = new DigitalInput(0);

    private boolean note = false;

    private AbsoluteEncoder encoder;
    
    public RealIntake(){
        leftMotor = new SparkMax(Ports.Intake.MOTOR1, MotorType.kBrushless);
        rightMotor = new SparkMax(Ports.Intake.MOTOR2, MotorType.kBrushless);

        SparkBaseConfig leftConfig = new SparkMaxConfig();
        SparkBaseConfig rightConfig = new SparkMaxConfig();

        leftMotor.configure(leftConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
        rightMotor.configure(rightConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

        leftConfig = leftConfig.follow(rightMotor, true);

        leftMotor.configure(rightConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
        leftMotor.configure(rightConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);

        FaultLogger.register(leftMotor);
        FaultLogger.register(rightMotor);
        
        encoder = leftMotor.getAbsoluteEncoder();
    }

    public double getPosition() {
        return encoder.getPosition();
    }

    public double getVelocity() {
        return encoder.getVelocity(); 
    }
    
    @Override
    public void close() {
        leftMotor.close();
        rightMotor.close();
    }

    @Override
    public void setPower(double percentage) {
        leftMotor.set(percentage);
        rightMotor.set(percentage);
    }

    @Override
    public boolean beambreak() {
        return beambreak.get();
    }

    @Override
    public double current() {
        return leftMotor.getOutputCurrent();
    }

    @Override
    public boolean seenNote() {
        return note;
    }

}
