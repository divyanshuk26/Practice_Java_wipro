package abstraction;

public class CarSpeed {
    private boolean engineStatus;
    private int speed;
    private int fuelLevel;

    public void startEngine() {
        engineStatus = true;
    }

    public void stopEngine() {
        engineStatus = false;
        speed = 0;
    }

}
