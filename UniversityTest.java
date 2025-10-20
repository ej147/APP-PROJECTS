import java.util.Scanner;

class Admission {
    void admissionProcess() {
        System.out.println("General admission process.");
    }
}

class UndergraduateAdmission extends Admission {
    @Override
    void admissionProcess() {
        System.out.println("Merit + Entrance Test");
    }
}

class PostgraduateAdmission extends Admission {
    @Override
    void admissionProcess() {
        System.out.println("Written Test + Interview");
    }
}

public class UniversityTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter admission type (ug/pg): ");
        String type = sc.nextLine();

        Admission a;
        if (type.equalsIgnoreCase("ug")) {
            a = new UndergraduateAdmission();
        } else {
            a = new PostgraduateAdmission();
        }

        a.admissionProcess();
    }
}
