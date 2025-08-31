// Base class
class Vehicle {
    protected String make;
    protected String model;
    protected int year;
    protected double fuelLevel;

    public Vehicle(String make, String model, int year, double fuelLevel) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelLevel = fuelLevel;
    }

    public void startVehicle() {
        System.out.println(make + " " + model + " started.");
    }

    public void stopVehicle() {
        System.out.println(make + " " + model + " stopped.");
    }

    public void refuel(double amount) {
        fuelLevel += amount;
        System.out.println(make + " " + model + " refueled. Current fuel: " + fuelLevel);
    }

    public void displayVehicleInfo() {
        System.out.println(year + " " + make + " " + model + " | Fuel Level: " + fuelLevel);
    }
}

// Derived classes
class Car extends Vehicle {
    public Car(String make, String model, int year, double fuelLevel) {
        super(make, model, year, fuelLevel);
    }
}

class Truck extends Vehicle {
    public Truck(String make, String model, int year, double fuelLevel) {
        super(make, model, year, fuelLevel);
    }
}

class Motorcycle extends Vehicle {
    public Motorcycle(String make, String model, int year, double fuelLevel) {
        super(make, model, year, fuelLevel);
    }
}

public class MainVehicleTest {
    public static void main(String[] args) {
        Vehicle v1 = new Car("Toyota", "Camry", 2020, 50);
        Vehicle v2 = new Truck("Ford", "F-150", 2019, 80);
        Vehicle v3 = new Motorcycle("Yamaha", "R15", 2021, 15);

        // Polymorphic behavior
        Vehicle[] vehicles = { v1, v2, v3 };
        for (Vehicle v : vehicles) {
            v.startVehicle();
            v.refuel(10);
            v.displayVehicleInfo();
            v.stopVehicle();
        }

        // Comments:
        // Reusability: Same Vehicle base class reused for Car, Truck, Motorcycle.
        // Extensibility: New vehicle types (Bus, ElectricCar) can be added by extending Vehicle.
        // Benefit: Avoids code duplication; all share common methods (start, stop, refuel).
    }
}
