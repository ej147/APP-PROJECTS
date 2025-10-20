package bin;
import java.util.Scanner;

class Employee {
    double baseSalary;

    Employee(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {
    double bonus;

    Manager(double baseSalary, double bonus) {
        super(baseSalary);
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return baseSalary + bonus;
    }
}

class Developer extends Employee {
    double overtimePay;

    Developer(double baseSalary, double overtimePay) {
        super(baseSalary);
        this.overtimePay = overtimePay;
    }

    @Override
    double calculateSalary() {
        return baseSalary + overtimePay;
    }
}

public class SalaryTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter employee type (manager/developer): ");
        String type = sc.nextLine();

        System.out.print("Enter base salary: ");
        double base = sc.nextDouble();

        Employee e;
        if (type.equalsIgnoreCase("manager")) {
            System.out.print("Enter bonus: ");
            double bonus = sc.nextDouble();
            e = new Manager(base, bonus);
        } else {
            System.out.print("Enter overtime pay: ");
            double ot = sc.nextDouble();
            e = new Developer(base, ot);
        }

        System.out.println(type + " Salary: " + e.calculateSalary());
        sc.close();
    }
}
