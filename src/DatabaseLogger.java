class DatabaseLogger implements Observer {
    private final String name;

    public DatabaseLogger(String name) {
        this.name = name;
    }

    @Override
    public void update(String eventType, Object data) {
        System.out.println("  [" + name + "] 💾 Writing to DB: " + eventType +
                "=" + data + " (Thread: " + Thread.currentThread().getName() + ")");
    }

    @Override
    public String getName() {
        return name;
    }
}
