import java.util.Scanner;

class Vehicle {
    void speed() {
        System.out.println("Vehicle speed varies.");
    }
}

class Car extends Vehicle {
    @Override
    void speed() {
        System.out.println("Car runs at 100 km/h");
    }
}

class Bike extends Vehicle {
    @Override
    void speed() {
        System.out.println("Bike runs at 80 km/h");
    }
}

public class VehicleTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter vehicle type (car/bike): ");
        String type = sc.nextLine();

        Vehicle v;
        if (type.equalsIgnoreCase("car")) {
            v = new Car();
        } else {
            v = new Bike();
        }
        v.speed();
    }
}