import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Car car = null;

        while (true) {
            System.out.println("\n=== Quantum Car Factory ===");
            System.out.println("1. Create a new car");
            System.out.println("2. Start");
            System.out.println("3. Stop");
            System.out.println("4. Accelerate");
            System.out.println("5. Brake");
            System.out.println("6. Replace Engine");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.println("Choose engine type:");
                    System.out.println("1. Gasoline");
                    System.out.println("2. Electronic");
                    System.out.println("3. Hybrid");
                    System.out.print("Choose: ");
                    int engineChoice = scanner.nextInt();
                    String engineType = switch (engineChoice) {
                        case 1 -> "gasoline";
                        case 2 -> "electronic";
                        case 3 -> "hybrid";
                        default -> null;
                    };
                    if (engineType != null) {
                        car = CarFactory.createCar(engineType);
                        System.out.println("Car created with " + engineType + " engine!");
                    } else {
                        System.out.println("Invalid engine choice!");
                    }
                }
                case 2 -> {
                    if (car == null) System.out.println("No car created yet!");
                    else car.start();
                }
                case 3 -> {
                    if (car == null) System.out.println("No car created yet!");
                    else car.stop();
                }
                case 4 -> {
                    if (car == null) System.out.println("No car created yet!");
                    else {
                        car.accelerate();
                        System.out.println("Engine info: " + car.getEngineInfo());
                    }
                }
                case 5 -> {
                    if (car == null) System.out.println("No car created yet!");
                    else {
                        car.brake();
                        System.out.println("Engine info: " + car.getEngineInfo());
                    }
                }
                case 6 -> {
                    if (car == null) {
                        System.out.println("No car created yet!");
                    } else {
                        System.out.println("Choose new engine type:");
                        System.out.println("1. Gasoline");
                        System.out.println("2. Electronic");
                        System.out.println("3. Hybrid");
                        System.out.print("Choose: ");
                        int engineChoice = scanner.nextInt();
                        String engineType = switch (engineChoice) {
                            case 1 -> "gasoline";
                            case 2 -> "electronic";
                            case 3 -> "hybrid";
                            default -> null;
                        };
                        if (engineType != null) {
                            CarFactory.replaceEngine(car, engineType);
                        } else {
                            System.out.println("Invalid engine choice!");
                        }
                    }
                }
                case 7 -> {
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}