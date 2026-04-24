import Engines.ElectronicEngine;
import Engines.GasolineEngine;
import Engines.MixedHybridEngine;
import Engines.IEngine;

public class CarFactory {

    public Car createCar(String engineType) {
        IEngine engine = buildEngine(engineType);
        if (engine == null) {
            System.out.println("Unknown engine type: " + engineType);
            return null;
        }
        return new Car(engine);
    }

    public void replaceEngine(Car car, String engineType) {
        IEngine engine = buildEngine(engineType);
        if (engine == null) {
            System.out.println("Unknown engine type: " + engineType);
            return;
        }
        car.setEngine(engine);
    }

    private IEngine buildEngine(String engineType) {
        return switch (engineType.toLowerCase()) {
            case "gas" -> new GasolineEngine();
            case "electric" -> new ElectronicEngine();
            case "hybrid" -> new MixedHybridEngine();
            default -> null;
        };
    }

}
