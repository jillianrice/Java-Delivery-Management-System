public abstract class DeliveryVehicle {
    
    protected String name;
    protected double lengthMeters;
    protected double capacityKg;
    
    public DeliveryVehicle(String name, double lengthMeters, double capacityKg) {
        this.name = name;
        this.lengthMeters = lengthMeters;
        this.capacityKg = capacityKg;
    }
    
    public String getName() {
        return name;
    }
    
    public abstract int calcFuelConsumption();
    
    public abstract void displayVehicleInfo();
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DeliveryVehicle)) return false;
        DeliveryVehicle other = (DeliveryVehicle) obj;
        return this.name.equalsIgnoreCase(other.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
