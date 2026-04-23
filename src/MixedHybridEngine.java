public class MixedHybridEngine implements Engine {

    private GasolineEngine gasEngine = new GasolineEngine();
    private ElectronicEngine electricEngine = new ElectronicEngine();
    private int speed;

    private Engine getActiveEngine() {
        return speed < 50 ? electricEngine : gasEngine;
    }

    @Override
    public void increase() { getActiveEngine().increase(); }

    @Override
    public void decrease() { getActiveEngine().decrease(); }

    @Override
    public void setSpeed(int speed) {
        boolean wasElectric = this.speed < 50;
        boolean nowElectric = speed < 50;

        this.speed = speed;

        if (wasElectric != nowElectric) {
            if (wasElectric) electricEngine.setSpeed(0);
            else gasEngine.setSpeed(0);
        }

        getActiveEngine().setSpeed(speed);
    }

    @Override
    public int getSpeed() { return speed; }

    public String getActiveEngineName() {
        return speed < 50 ? "Electronic" : "Gasoline";
    }
}