package org.sciborgs1155.robot.intake;

public class NoIntake implements IntakeIO, AutoCloseable{

    @Override
    public void close() {}

    @Override
    public void setPower(double percentage) {}

    @Override
    public boolean beambreak() {
        return false;
    }

    @Override
    public double current() {
        return 0;
    }

    @Override
    public boolean seenNote() {
       return false;
    }

}
