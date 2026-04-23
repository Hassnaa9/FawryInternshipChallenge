public class CarFactory {

    public static Car createCar(String engineType) {
        return switch (engineType.toLowerCase()) {
            case "gasoline"   -> new Car(new GasolineEngine());
            case "electronic" -> new Car(new ElectronicEngine());
            case "hybrid"     -> new Car(new MixedHybridEngine());
            default -> throw new IllegalArgumentException("Unknown engine type: " + engineType);
        };
    }

    public static void replaceEngine(Car car, String engineType) {
        Engine newEngine = switch (engineType.toLowerCase()) {
            case "gasoline"   -> new GasolineEngine();
            case "electronic" -> new ElectronicEngine();
            case "hybrid"     -> new MixedHybridEngine();
            default -> throw new IllegalArgumentException("Unknown engine type: " + engineType);
        };
        car.setEngine(newEngine);
    }
}