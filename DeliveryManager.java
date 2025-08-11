import java.util.ArrayList;

public class DeliveryManager {
    
    private ArrayList<DeliveryVehicle> fleet;
    
    public DeliveryManager() {
        fleet = new ArrayList<>();
    }
    
    public void addVehicle(DeliveryVehicle vehicle) {
        fleet.add(vehicle);
    }
    
    public void displayAllVehicles() {
        for (DeliveryVehicle v : fleet) {
            v.displayVehicleInfo();
            System.out.println();
        }
    }
    
    public int calcTotalFuelConsumption() {
        int total = 0;
        for (DeliveryVehicle v : fleet) {
            total += v.calcFuelConsumption();
        }
        return total;
    }
    
    public void processDispatch(DeliveryVehicle v, String date) {
        if (v instanceof Operational) {
            try {
                ((Operational) v).scheduleDelivery(date);
                ((Operational) v).notifyDrivers();
            } catch (TrafficJamException e) {
                System.out.println("Error scheduling: " + v.getName() + " - " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Vehicle " + v.getName() + " does not support deliveries.");
        }
    }
}
