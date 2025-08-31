public class Car {
    // Instance variables (attributes)
    String brand;
    String model;
    int year;
    String color;
    boolean isRunning;

    // Constructor
    public Car(String brand, String model, int year, String color) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.isRunning = false; // initially engine is off
    }

    // Methods
    public void startEngine() {
        if (!isRunning) {
            isRunning = true;
            System.out.println(brand + " " + model + " engine started.");
        } else {
            System.out.println(brand + " " + model + " is already running.");
        }
    }

    public void stopEngine() {
        if (isRunning) {
            isRunning = false;
            System.out.println(brand + " " + model + " engine stopped.");
        } else {
            System.out.println(brand + " " + model + " is already off.");
        }
    }

    public void displayInfo() {
        System.out.println("Car Info: " + year + " " + brand + " " + model + " (" + color + ")");
    }

    public int getAge() {
        int currentYear = java.time.Year.now().getValue();
        return currentYear - year;
    }

    public static void main(String[] args) {
        // Creating car objects
        Car car1 = new Car("Toyota", "Camry", 2018, "Blue");
        Car car2 = new Car("Honda", "Civic", 2020, "Red");
        Car car3 = new Car("Tesla", "Model 3", 2022, "White");

        // Demonstrating methods
        car1.displayInfo();
        car1.startEngine();
        System.out.println("Car age: " + car1.getAge() + " years");
        car1.stopEngine();

        car2.displayInfo();
        car2.startEngine();
        car2.stopEngine();

        car3.displayInfo();
        car3.startEngine();

        // Explanation:
        // Each object (car1, car2, car3) maintains its own state (brand, model, running state).
        // Just like real cars in the real world: each has unique properties but shares common behaviors.
    }
}
