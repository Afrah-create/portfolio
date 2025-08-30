// Superclass with protected members to make them accessible in subclass
class Vehicle {
    protected String brand;
    protected int maxSpeed;
    
    public Vehicle(String brand, int maxSpeed) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
    }
    
    public void start() {
        System.out.println("Vehicle " + brand + " is starting...");
    }
    
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Max Speed: " + maxSpeed + " km/h");
    }
}

// Subclass with its own method and variable
class Car extends Vehicle {
    protected int doors;
    
    public Car(String brand, int maxSpeed, int doors) {
        super(brand, maxSpeed);
        this.doors = doors;
    }
    
    public void honk() {
        System.out.println("Car " + brand + " is honking: Beep beep!");
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Car - Brand: " + brand + ", Max Speed: " + maxSpeed + " km/h, Doors: " + doors);
    }
}

public class InheritanceCastingDemo {
    public static void main(String[] args) {
        System.out.println("=== INHERITANCE AND CASTING DEMONSTRATION ===\n");
        
        // 1. Create objects and demonstrate implicit casting
        System.out.println("1. IMPLICIT CASTING (Subclass to Superclass):");
        Car myCar = new Car("Toyota", 180, 4);
        
        // Implicit cast - Car object assigned to Vehicle reference
        Vehicle myVehicle = myCar;  // Implicit casting
        
        System.out.println("Calling superclass methods on both references:");
        myCar.start();           // Called on Car reference
        myVehicle.start();       // Called on Vehicle reference (same object)
        
        System.out.println("\nAccessing data members:");
        System.out.println("Car reference - Brand: " + myCar.brand + ", Doors: " + myCar.doors);
        System.out.println("Vehicle reference - Brand: " + myVehicle.brand);
        // System.out.println("Doors: " + myVehicle.doors); // This would cause compile error!
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // 2. Demonstrate supertype reference assigned to subtype variable
        System.out.println("2. SUPERTYPE REFERENCE WITH SUBTYPE OBJECT:");
        Vehicle vehicle1 = new Car("Honda", 200, 2);  // Supertype reference, subtype object
        
        vehicle1.start();        // Can call superclass methods
        vehicle1.displayInfo();  // Calls overridden method in Car (polymorphism)
        
        // vehicle1.honk();      // This would cause compile error - method not in Vehicle
        System.out.println("Note: Cannot call subclass-specific methods on supertype reference");
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // 3. Explicit casting demonstration
        System.out.println("3. EXPLICIT CASTING (Superclass to Subclass):");
        
        // We have a Vehicle reference pointing to a Car object
        Vehicle vehicle2 = new Car("BMW", 250, 4);
        
        System.out.println("Before casting - can only use Vehicle methods:");
        vehicle2.displayInfo();
        
        // Explicit cast to access Car-specific methods
        if (vehicle2 instanceof Car) {  // Safe casting check
            Car castedCar = (Car) vehicle2;  // Explicit casting
            System.out.println("\nAfter explicit casting - can use Car methods:");
            castedCar.honk();
            System.out.println("Doors: " + castedCar.doors);
        }
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // 4. Demonstrate potential casting issues
        System.out.println("4. CASTING SAFETY DEMONSTRATION:");
        
        Vehicle pureVehicle = new Vehicle("Generic", 120);
        
        System.out.println("Checking if Vehicle object can be cast to Car:");
        if (pureVehicle instanceof Car) {
            Car attemptCast = (Car) pureVehicle;
            System.out.println("Safe to cast!");
        } else {
            System.out.println("Cannot cast Vehicle to Car - would cause ClassCastException");
            System.out.println("instanceof check prevents runtime error");
        }
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // 5. Polymorphism demonstration
        System.out.println("5. POLYMORPHISM WITH MIXED OBJECTS:");
        
        Vehicle[] vehicles = {
            new Vehicle("Motorcycle", 160),
            new Car("Tesla", 300, 4),
            new Car("Ford", 220, 2)
        };
        
        System.out.println("Calling displayInfo() on mixed object types:");
        for (Vehicle v : vehicles) {
            v.displayInfo();  // Calls appropriate version based on actual object type
            
            // Use explicit casting when needed
            if (v instanceof Car) {
                Car c = (Car) v;
                c.honk();
            }
            System.out.println();
        }
        
        System.out.println("=== SUMMARY ===");
        System.out.println("• Implicit casting: Subclass → Superclass (always safe)");
        System.out.println("• Explicit casting: Superclass → Subclass (requires instanceof check)");
        System.out.println("• Supertype references can hold subtype objects");
        System.out.println("• Polymorphism: Method calls resolved at runtime based on actual object type");
        System.out.println("• Protected members accessible in subclasses");
    }
}