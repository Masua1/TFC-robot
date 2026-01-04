package org.sciborgs1155.robot.feeder;

import com.revrobotics.sim.SparkMaxSim;

import edu.wpi.first.wpilibj.DigitalInput;

public class SimFeeder implements FeederIO{
    private final SparkMaxSim simMotor = new SparkMaxSim(null, null);
    private final DigitalInput beambreak = new DigitalInput(0);

    @Override
    public void close() throws Exception {
        simMotor.disable();
        beambreak.close();
    }

    @Override
    public void setPower(double power) {
        if(beambreak() == true){
            simMotor.setMotorCurrent(power);
        }
        else{
            simMotor.setMotorCurrent(0);
        }
    }

    @Override
    public double current() {
        return simMotor.getMotorCurrent();
    }

    @Override
    public boolean beambreak() {
        return beambreak.get();
    }

}
