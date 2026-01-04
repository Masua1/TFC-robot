package org.sciborgs1155.robot.elevator;

import org.sciborgs1155.robot.Constants.Robot;
//import org.sciborgs1155.robot.elevator.ElevatorConstants.*;

//import com.revrobotics.AbsoluteEncoder;
//import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase implements AutoCloseable, ElevatorIO{


    public ElevatorIO hardware;

    //TODO constructer

    public Elevator(ElevatorIO hardware) {
        this.hardware = hardware;
    }
    public static Elevator create(){
        if (Robot.isReal() ){
            return new Elevator(new RealElevator());
        }
        else {
            return new Elevator(new SimElevator());
        }
    }
    @Override
    public double velocity() {
        return hardware.velocity();
    }
    @Override
    public double position() {
        return hardware.position();
    }
    @Override
    public void setTargetVelocity() {
        hardware.setTargetVelocity();
    }
    @Override
    public void close(){
        hardware.close();
    }
}
