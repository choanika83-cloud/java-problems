class Car {
    String owner;
    String brandName;
    int serielNumber;
    double fuelLevel;
    boolean isRunning;

    Car(String o, String b, int s, double f, boolean r) {
        owner = o;
        brandName = b;
        serielNumber = s;
        fuelLevel = f;
        isRunning = r;
    }

    void start() {
        if (!isRunning && fuelLevel > 0.0) {
            isRunning = true;
            System.out.println("the car has been started");
        } else if (!isRunning && fuelLevel == 0.0) {
            System.out.println("the car cannot run");
        } else {
            System.out.println("the car is already running");
        }
    }

    double checkFuel() {
        System.out.println("fuel level: " + fuelLevel);
        return fuelLevel;
    }

    void stop() {
        if (isRunning) {
            isRunning = false;
            System.out.println("the car has been stopped");
        } else {
            System.out.println("the car is already turned off");
        }
    }
}

public class Problem_5 {
    public static void main(String[] args) {
        Car c = new Car("anika", "toyota", 1023, 50.8, false);
        c.checkFuel();
        c.start();
        c.stop();
    }
}