import java.util.Scanner;

class Shape {
    double area() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double r) {
        this.radius = r;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double l, double b) {
        this.length = l;
        this.breadth = b;
    }

    @Override
    double area() {
        return length * breadth;
    }
}

public class ShapeTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter shape (circle/rectangle): ");
        String type = sc.nextLine();

        Shape s;
        if (type.equalsIgnoreCase("circle")) {
            System.out.print("Enter radius: ");
            double r = sc.nextDouble();
            s = new Circle(r);
        } else {
            System.out.print("Enter length: ");
            double l = sc.nextDouble();
            System.out.print("Enter breadth: ");
            double b = sc.nextDouble();
            s = new Rectangle(l, b);
        }

        System.out.println(type + " Area: " + s.area());
    }
}
