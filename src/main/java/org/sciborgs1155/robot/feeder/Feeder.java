package org.sciborgs1155.robot.feeder;

import org.sciborgs1155.robot.Constants.Robot;

public class Feeder implements FeederIO, AutoCloseable{
    private final FeederIO hardware;

    public Feeder(FeederIO hardware){
        this.hardware = hardware;
    }

    public static Feeder create(){
        if(Robot.isReal()){
            return new Feeder(new RealFeeder());
        }
        else{
            return new Feeder(new SimFeeder());
        }
    }

    @Override
    public void close() throws Exception {
        hardware.close();
    }

    @Override
    public void setPower(double power) {
        hardware.setPower(power);
    }

    @Override
    public double current() {
        return hardware.current();
    }

    @Override
    public boolean beambreak() {
        return hardware.beambreak();
    }

}
