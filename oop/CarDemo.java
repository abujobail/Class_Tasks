class Car {

    private String owner;
    private String brand;
    private String serialNumber;
    private double fuelLevel;
    private boolean isRunning;

    Car(String owner, String brand, String serialNumber, double fuelLevel) {
        this.owner = owner;
        this.brand = brand;
        this.serialNumber = serialNumber;
        this.fuelLevel = fuelLevel;
        this.isRunning = false;
    }

    void start() {
        if (fuelLevel > 0) {
            isRunning = true;
            System.out.println("Car started.");
        } else {
            System.out.println("Cannot start. No fuel!");
        }
    }

    void stop() {
        isRunning = false;
        System.out.println("Car stopped.");
    }

    void checkFuel() {
        System.out.println("Fuel level: " + fuelLevel + " liters");
    }

    void drive(double distance) {
        if (isRunning) {
            double fuelUsed = distance * 0.1;

            if (fuelUsed <= fuelLevel) {
                fuelLevel -= fuelUsed;
                System.out.println("Car driven for " + distance + " km");
            } else {
                System.out.println("Not enough fuel to drive that distance!");
            }
        } else {
            System.out.println("Start the car first!");
        }
    }

    void showInfo() {
        System.out.println("Owner: " + owner);
        System.out.println("Brand: " + brand);
        System.out.println("Serial Number: " + serialNumber);
        System.out.println("Fuel Level: " + fuelLevel);
        System.out.println("Is Running: " + isRunning);
    }
}

public class CarDemo {

    public static void main(String[] args) {

        Car car1 = new Car("Abu Jobail", "Toyota", "SN12345", 20);

        car1.showInfo();
        car1.start();
        car1.drive(50);
        car1.checkFuel();
        car1.stop();
        car1.showInfo();
    }
}