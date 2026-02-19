class FaultyObserver implements Observer {
    private final String name;

    public FaultyObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String eventType, Object data) {
        if (Math.random() > 0.5) {
            throw new RuntimeException("Simulated failure in " + name);
        }
        System.out.println("  [" + name + "] 🎲 Lucky success this time");
    }

    @Override
    public String getName() {
        return name;
    }
}
