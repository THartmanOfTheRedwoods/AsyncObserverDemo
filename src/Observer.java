interface Observer {
    void update(String eventType, Object data);

    String getName(); // For logging/debugging
}
