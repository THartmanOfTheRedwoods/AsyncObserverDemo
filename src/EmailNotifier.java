class EmailNotifier implements Observer {
    private final String name;

    public EmailNotifier(String name) {
        this.name = name;
    }

    @Override
    public void update(String eventType, Object data) {
        System.out.println("  [" + name + "] 📧 Sending email for " + eventType +
                ": " + data + " (Thread: " + Thread.currentThread().getName() + ")");
    }

    @Override
    public String getName() {
        return name;
    }
}
