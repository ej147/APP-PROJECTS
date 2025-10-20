class HelloThread extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hello");
            try { Thread.sleep(500); } catch (Exception e) {}
        }
    }
}

class WelcomeThread extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Welcome");
            try { Thread.sleep(500); } catch (Exception e) {}
        }
    }
}

public class GreetingsThreads {
    public static void main(String[] args) {
        HelloThread h = new HelloThread();
        WelcomeThread w = new WelcomeThread();

        h.start();
        w.start();
    }
}