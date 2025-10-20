import java.util.Scanner;

class Customer {
    double getDiscount() {
        return 0.0;
    }
}

class RegularCustomer extends Customer {
    @Override
    double getDiscount() {
        return 5.0;
    }
}

class PremiumCustomer extends Customer {
    @Override
    double getDiscount() {
        return 10.0;
    }
}

public class ShoppingTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter customer type (regular/premium): ");
        String type = sc.nextLine();

        Customer c;
        if (type.equalsIgnoreCase("regular")) {
            c = new RegularCustomer();
        } else {
            c = new PremiumCustomer();
        }

        System.out.println(type + " Customer Discount: " + c.getDiscount() + "%");
    }
}
