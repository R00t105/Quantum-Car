import Engines.IEngine;

public class Car {

    private int speed = 0;
    private boolean running = false;
    private IEngine engine;

    public Car(IEngine engine){
        this.engine = engine;
    }

    public void setEngine(IEngine engine) {
        this.engine = engine;
        System.out.println("Engine replaced successfully.");
    }

    public void start(){
        running = true;
        speed = 0;
        engine.start();
        System.out.println("Car started at 0 km/h.");
    }

    public void stop() {
        if (speed != 0) {
            System.out.println("Cannot stop: speed must be 0 first.");
            return;
        }
        running = false;
        engine.stop();
        System.out.println("Car stopped.");
    }

    public void accelerate() {
        if (!running) {
            System.out.println("Start the car first.");
            return;
        }
        if (speed >= 200) {
            System.out.println("Max speed reached: 200 km/h.");
            return;
        }
        speed += 20;
        engine.setSpeed(speed);
        System.out.println("Car accelerated to: " + speed + " km/h");
    }

    public void brake() {
        if (speed <= 0) {
            System.out.println("Car is already stopped.");
            return;
        }
        speed -= 20;
        if (speed < 0) speed = 0;
        engine.setSpeed(speed);
        System.out.println("Car braked to: " + speed + " km/h");
    }

    public int getSpeed() {
        return speed;
    }

    public IEngine getEngine() {
        return engine;
    }

}
