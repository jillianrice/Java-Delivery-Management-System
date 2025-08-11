public class Main {
    public static void main(String[] args) {
        
        DeliveryManager manager = new DeliveryManager();
        
        CargoVan van1 = new CargoVan("Blue Van", 5.0, 1500, true, true);
        CargoVan van2 = new CargoVan("Red Van", 4.5, 1000, false, false);
        
        manager.addVehicle(van1);
        manager.addVehicle(van2);
        
        manager.displayAllVehicles();
        
        try {
            manager.processDispatch(van1, "2025-08-15");
            manager.processDispatch(van2, "2025-08-16");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            System.out.println("Processing Completed.");
        }
        
        System.out.println("Total Fuel Consumption: " + manager.calcTotalFuelConsumption() + " L");
        
        Operational.displaySafetyProtocol();
    }
}
