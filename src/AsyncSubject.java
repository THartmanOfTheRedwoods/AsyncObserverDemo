import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

class AsyncSubject implements Subject {
    private final List<Observer> observers = new CopyOnWriteArrayList<>();
    private final ExecutorService executor;
    private final boolean waitForCompletion;

    public AsyncSubject(int threadPoolSize) {
        this(threadPoolSize, false);
    }

    public AsyncSubject(int threadPoolSize, boolean waitForCompletion) {
        /*
        Subject owned thread-pool is superior to Observer threads because:
            Centralizes resource management – One pool to rule them all
            Bounds concurrency – Control maximum simultaneous observers
            Backpressure handling – This queueing limits/prevents memory exhaustion
            Clean shutdown – Subject can shut down pool, and all observers must stop
        */
        this.executor = Executors.newFixedThreadPool(
                threadPoolSize,
                new ThreadFactory() {
                    private final AtomicInteger counter = new AtomicInteger(0);

                    @Override
                    public Thread newThread(Runnable r) {
                        Thread t = new Thread(r, "ObserverWorker-" + counter.incrementAndGet());
                        t.setDaemon(true); // Don't block JVM shutdown
                        return t;
                    }
                }
        );
        this.waitForCompletion = waitForCompletion;
    }

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
        System.out.println("[Subject] Attached: " + observer.getName());
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
        System.out.println("[Subject] Detached: " + observer.getName());
    }

    @Override
    public void notifyObservers(String eventType, Object data) {
        System.out.println("[Subject] Notifying " + observers.size() + " observers of event: " + eventType);

        List<Future<?>> futures = new ArrayList<>();

        for (Observer observer : observers) {
            Future<?> future = executor.submit(() -> {
                try {
                    // Simulate some processing time variation
                    Thread.sleep((long) (Math.random() * 100));
                    observer.update(eventType, data);
                } catch (Exception e) {
                    System.err.println("[ERROR] Observer " + observer.getName() +
                            " failed: " + e.getMessage());
                }
            });

            if (waitForCompletion) {
                futures.add(future);
            }
        }

        // Optional: wait for all observers to complete (blocking)
        if (waitForCompletion) {
            for (Future<?> f : futures) {
                try {
                    f.get(); // Block until this observer completes
                } catch (InterruptedException | ExecutionException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("[ERROR] Waiting for observer: " + e.getMessage());
                }
            }
            System.out.println("[Subject] All observers completed");
        }
        System.out.println("~~~ [Subject] Moving on ~~~");
    }

    @Override
    public void shutdown() {
        System.out.println("[Subject] Shutting down...");
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        System.out.println("[Subject] Shutdown complete");
    }
}
