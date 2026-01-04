package org.sciborgs1155.robot.feeder;

import org.sciborgs1155.lib.FaultLogger;
import org.sciborgs1155.robot.Ports;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj.DigitalInput;

public class RealFeeder implements FeederIO {
    private final SparkMax motor;
    private final DigitalInput beambreak = new DigitalInput(0);

    public RealFeeder(){
        motor = new SparkMax(Ports.Feeder.MOTOR, MotorType.kBrushless);

        SparkBaseConfig config = new SparkMaxConfig();

        motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

        FaultLogger.register(motor);
    }

    @Override
    public void setPower(double power) {
        if (beambreak() == true){
            motor.set(power);
        }
        else{
            motor.set(0);
        }
    }

    @Override
    public double current() {
        return motor.getOutputCurrent();
    }

    @Override
    public boolean beambreak() {
        return beambreak.get();
    }

    @Override
    public void close() throws Exception {
        motor.close();
        beambreak.close();
    }

}
