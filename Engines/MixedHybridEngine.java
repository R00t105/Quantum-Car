package Engines;

public class MixedHybridEngine implements IEngine{

    private int speed = 0;
    private final GasolineEngine gasolineEngine = new GasolineEngine();
    private final ElectronicEngine electronicEngine = new ElectronicEngine();

    @Override
    public void start() {
        System.out.println("Hybrid Engine has been started.");
        electronicEngine.start();
    }

    @Override
    public void stop() {
        System.out.println("Hybrid Engine has been stopped.");
        // Stop the active engine
        if (speed < 50) {
            electronicEngine.stop();
        } else {
            gasolineEngine.stop();
        }
    }

    @Override
    public void increase() {
        speed++;
        notifyActiveEngine();
    }

    @Override
    public void decrease() {
        if (speed > 0)
            speed--;
        notifyActiveEngine();
    }

    @Override
    public void setSpeed(int newSpeed) {
        this.speed = newSpeed;
        notifyActiveEngine();
    }

    private void notifyActiveEngine() {
        if (speed < 50) {
            electronicEngine.setSpeed(speed);
            System.out.println("Hybrid: using Electric engine at " + speed + " km/h");
        } else {
            gasolineEngine.setSpeed(speed);
            System.out.println("Hybrid: switching to Gasoline engine at " + speed + " km/h");
        }
    }
}
