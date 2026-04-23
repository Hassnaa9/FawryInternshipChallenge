public class Car {
    private Engine engine;
    private int speed;
    private boolean isStarted = false;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        isStarted = true;
        speed = 0;
        engine.setSpeed(0);
        System.out.println("Car started | Speed: " + speed);
    }

    public void stop() {
        if (!isStarted) {
            System.out.println("Car is not started yet!");
            return;
        }
        if (speed != 0) {
            System.out.println("Can't stop! Speed must be 0 first. Current speed is: " + speed);
            return;
        }
        isStarted = false;
        System.out.println("Car stopped.");
    }

    public void accelerate() {
        if (!isStarted) {
            System.out.println("Car is not started yet!");
            return;
        }
        if (speed + 20 <= 200) {
            speed += 20;
            engine.setSpeed(speed);
            System.out.println("Accelerated | Speed: " + speed);
        } else {
            System.out.println("Max speed reached! (200 km/h)");
        }
    }

    public void brake() {
        if (!isStarted) {
            System.out.println("Car is not started yet!");
            return;
        }
        if (speed - 20 >= 0) {
            speed -= 20;
            engine.setSpeed(speed);
            System.out.println("Braked | Speed: " + speed);
        } else {
            System.out.println("Already at minimum speed!");
        }
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
        this.speed = 0;
        System.out.println("Engine replaced!");
    }

    public String getEngineInfo() {
        if (engine instanceof MixedHybridEngine) {
            return "Hybrid Car - Active engine: " + ((MixedHybridEngine) engine).getActiveEngineName();
        }
        return engine.getClass().getSimpleName();
    }
}