/**
 * Thread-safe asynchronous Observer pattern implementation
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Async Observer Pattern Demo ===\n");

        // Create subject with 3 threads in pool
        Subject subject = new AsyncSubject(3);

        // Create observers
        Observer email1 = new EmailNotifier("Email-A");
        Observer email2 = new EmailNotifier("Email-B");
        Observer dbLogger = new DatabaseLogger("DB-Logger");
        Observer analytics = new SlowAnalyticsObserver("Analytics");
        Observer faulty = new FaultyObserver("Faulty-1");
        Observer faulty2 = new FaultyObserver("Faulty-2");

        // Attach observers
        subject.attach(email1);
        subject.attach(email2);
        subject.attach(dbLogger);
        subject.attach(analytics);
        subject.attach(faulty);
        subject.attach(faulty2);

        System.out.println("\n--- Event 1: User Registration ---");
        subject.notifyObservers("USER_REGISTERED", "user123@example.com");

        // Small delay to show async behavior
        Thread.sleep(100);

        System.out.println("\n--- Event 2: Order Placed ---");
        subject.notifyObservers("ORDER_PLACED", "Order#9876 ($150.00)");

        // Let async tasks complete
        Thread.sleep(1000);

        System.out.println("\n--- Detaching Email-B ---");
        subject.detach(email2);

        System.out.println("\n--- Event 3: Password Changed ---");
        subject.notifyObservers("PASSWORD_CHANGED", "user123");

        Thread.sleep(1000);

        System.out.println("\n--- Shutdown ---");
        subject.shutdown();

        System.out.println("\n=== Demo Complete ===");
    }
}
