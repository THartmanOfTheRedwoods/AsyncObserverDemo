class SlowAnalyticsObserver implements Observer {
    private final String name;

    public SlowAnalyticsObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String eventType, Object data) {
        try {
            System.out.println("  [" + name + "] 📊 Starting heavy analytics... " +
                    "(Thread: " + Thread.currentThread().getName() + ")");
            Thread.sleep(500); // Simulate heavy work
            System.out.println("  [" + name + "] ✅ Analytics complete for " + eventType);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("  [" + name + "] ⚠️ Interrupted");
        }
    }

    @Override
    public String getName() { return name; }
}

