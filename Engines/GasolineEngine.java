package Engines;

public class GasolineEngine implements IEngine{

    private int speed = 0;

    @Override
    public void start() {
        System.out.println("Gasoline Engine has been started");
    }

    @Override
    public void stop() {
        System.out.println("Gasoline Engine has been stopped");
    }

    @Override
    public void increase() {
        speed++;
        System.out.println("Gasoline Engine speed: " + speed + " km/h");
    }

    @Override
    public void decrease() {
        if (speed > 0)
            speed--;
        System.out.println("Gasoline Engine speed: " + speed + " km/h");
    }

    @Override
    public void setSpeed(int newSpeed) {
        this.speed = newSpeed;
        System.out.println("Gasoline Engine set to: " + speed + " km/h");
    }
}
