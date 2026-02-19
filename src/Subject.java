interface Subject {
    void attach(Observer observer);

    void detach(Observer observer);

    void notifyObservers(String eventType, Object data);

    void shutdown(); // Graceful cleanup
}
