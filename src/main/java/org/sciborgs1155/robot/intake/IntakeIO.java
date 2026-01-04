package org.sciborgs1155.robot.intake;

public interface IntakeIO {
    void setPower(double percentage);
    boolean beambreak();
    double current();
    boolean seenNote();
}
