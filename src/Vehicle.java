abstract class Vehicle {
    private String vehicleId;
    private String driverName;
    private int capacity;

    public Vehicle(String vehicleId, String driverName, int capacity) {
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        this.capacity = capacity;
    }

    // Abstract method to be implemented by subclasses
    public abstract void displayInfo();

    // Getters and setters
    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }

    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    @Override
    public String toString() {
        return "Vehicle ID: " + vehicleId + ", Driver: " + driverName + ", Capacity: " + capacity;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicle vehicle = (Vehicle) obj;
        return vehicleId.equals(vehicle.vehicleId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleId);
    }
}