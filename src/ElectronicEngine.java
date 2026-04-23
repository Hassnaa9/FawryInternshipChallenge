public class ElectronicEngine implements Engine {
 
    private int speed;

    @Override
    public void increase() {
        speed++;
    }

    @Override
    public void decrease() {
        if (speed > 0) speed--;
    }

    @Override
    public void setSpeed(int speed) {
        this.speed = speed;
    }

    @Override
    public int getSpeed() {
        return speed;
    }

}
