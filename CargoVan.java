public class CargoVan extends DeliveryVehicle implements Operational {
    
    private boolean hasRefrigerationUnit;
    private boolean isRoadWorthy;
    
    public CargoVan(String name, double lengthMeters, double capacityKg, boolean hasRefrigerationUnit, boolean isRoadWorthy) {
        super(name, lengthMeters, capacityKg);
        this.hasRefrigerationUnit = hasRefrigerationUnit;
        this.isRoadWorthy = isRoadWorthy;
    }
    
    @Override
    public int calcFuelConsumption() {
        double baseRate = hasRefrigerationUnit ? 60.0 : 45.0;
        double capacityMultiplier = capacityKg / 1000.0;
        double consumption = lengthMeters * baseRate * capacityMultiplier;
        return (int) Math.round(consumption);
    }
    
    @Override
    public void displayVehicleInfo() {
        System.out.println("Vehicle Name: " + name);
        System.out.println("Length: " + lengthMeters + " meters");
        System.out.println("Capacity: " + capacityKg + " kg");
        System.out.println("Type: Cargo Van " + (hasRefrigerationUnit ? "with Refrigeration" : "no Refrigeration"));
        System.out.println("Fuel Consumption: " + calcFuelConsumption() + " L");
    }
    
    @Override
    public void scheduleDelivery(String date) throws TrafficJamException, IllegalArgumentException {
        if (date == null || date.isEmpty()) {
            throw new IllegalArgumentException("Date can't be empty");
        }
        if (!isRoadWorthy) {
            throw new TrafficJamException("Vehicle not roadworthy");
        }
        System.out.println("Scheduled delivery for " + name + " on " + date);
    }
}
