// Not needed
/*
package org.sciborgs1155.robot.shooter;

import static edu.wpi.first.units.Units.MetersPerSecond;

import org.sciborgs1155.robot.Ports;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.math.controller.PIDController;

public class SimShooter implements ShooterIO{
    public SimShooter(){
    }

    private final SparkMax motor1 = new SparkMax(Ports.Shooter.MOTOR1, MotorType.kBrushless);
    private final SparkMax motor2 = new SparkMax(Ports.Shooter.MOTOR1, MotorType.kBrushless);

    private final RelativeEncoder encoder = motor1.getEncoder();
    private final PIDController pid = new PIDController(8.5, 0, 0);

    @Override
    public void close() throws Exception {
    }

    @Override
    public double velocity() {
        return Shooter.getVelocity(MetersPerSecond);
    }

    @Override
    public double voltage() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'voltage'");
    }

    @Override
    public void setVoltage(double voltage) {
        motor1.set(voltage);
        motor2.set(voltage);
    }

}
**/
