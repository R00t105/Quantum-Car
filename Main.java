public class Main {
    public static void main(String[] args) {
        CarFactory factory = new CarFactory();

        // --- Test Gas Car ---
        System.out.println("=== Gas Car Test ===");
        Car gasCar = factory.createCar("gas");
        gasCar.start();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.brake();
        gasCar.brake();
        gasCar.stop();

        // --- Test Electric Car ---
        System.out.println("\n=== Electric Car Test ===");
        Car electricCar = factory.createCar("electric");
        electricCar.start();
        electricCar.accelerate();
        electricCar.stop();

        // --- Test Hybrid Car ---
        System.out.println("\n=== Hybrid Car Test ===");
        Car hybridCar = factory.createCar("hybrid");
        hybridCar.start();
        // Test electric mode (below 50 km/h)
        System.out.println("-- Testing electric mode (below 50 km/h) --");
        for (int i = 0; i < 2; i++) {
            hybridCar.accelerate();
        }
        // Test switching to gasoline mode (above 50 km/h)
        System.out.println("-- Testing gasoline mode (above 50 km/h) --");
        for (int i = 0; i < 3; i++) {
            hybridCar.accelerate();
        }
        // Test braking back to electric mode
        System.out.println("-- Testing braking back to electric mode --");
        for (int i = 0; i < 3; i++) {
            hybridCar.brake();
        }
        hybridCar.stop();

        // --- Test Max Speed Limit ---
        System.out.println("\n=== Max Speed Limit Test ===");
        Car testCar = factory.createCar("gas");
        testCar.start();
        for (int i = 0; i < 11; i++) {
            testCar.accelerate();
        }
        testCar.brake();
        testCar.brake();
        testCar.stop();

        // --- Test Engine Replacement ---
        System.out.println("\n=== Engine Replacement Test ===");
        Car replaceTestCar = factory.createCar("gas");
        System.out.println("Original engine type: " + replaceTestCar.getEngine().getClass().getSimpleName());
        factory.replaceEngine(replaceTestCar, "electric");
        System.out.println("After replacement: " + replaceTestCar.getEngine().getClass().getSimpleName());
        replaceTestCar.start();
        replaceTestCar.accelerate();
        replaceTestCar.stop();

        // --- Test Error Cases ---
        System.out.println("\n=== Error Cases Test ===");
        Car errorTestCar = factory.createCar("gas");
        // Try to accelerate without starting
        System.out.println("-- Trying to accelerate without starting --");
        errorTestCar.accelerate();
        // Try to stop without being at 0 speed
        System.out.println("-- Trying to stop without being at 0 speed --");
        errorTestCar.start();
        errorTestCar.accelerate();
        errorTestCar.stop(); // Should fail
        errorTestCar.brake();
        errorTestCar.brake();
        errorTestCar.stop(); // Should succeed

        // --- Test Unknown Engine Type ---
        System.out.println("\n=== Unknown Engine Type Test ===");
        Car unknownCar = factory.createCar("solar");
        if (unknownCar == null) {
            System.out.println("Correctly returned null for unknown engine type");
        }

        System.out.println("\n=== All Tests Completed ===");
    }
}