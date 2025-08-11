public interface Operational {
    
    void scheduleDelivery(String date) throws TrafficJamException, IllegalArgumentException;
    
    default void notifyDrivers() {
        System.out.println("Driver needed for " + getName());
    }
    
    String getName();
    
    static void displaySafetyProtocol() {
        System.out.println("Rule 1: Always wear seatbelts.");
        System.out.println("Rule 2: Check vehicle before departure.");
    }
}
