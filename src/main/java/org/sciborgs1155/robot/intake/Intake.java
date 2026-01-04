package org.sciborgs1155.robot.intake;

import org.sciborgs1155.robot.Constants.Robot;

public class Intake implements IntakeIO, AutoCloseable{
    private final IntakeIO hardware;

    public Intake(IntakeIO hardware){
        this.hardware = hardware;
    }

    public static Intake create(){
        if (Robot.isReal()){
            return new Intake(new RealIntake());
        }
        else{
            return new Intake(new NoIntake());
        }
    }


    @Override
    public void setPower(double percentage) {
        hardware.setPower(percentage);
    }

    @Override
    public boolean beambreak() {
        return hardware.beambreak();
    }

    @Override
    public double current() {
        return hardware.current();
    }

    @Override
    public boolean seenNote() {
        return hardware.seenNote();
    }

    @Override
    public void close() throws Exception {
        ((Intake) hardware).close();
    }
}
