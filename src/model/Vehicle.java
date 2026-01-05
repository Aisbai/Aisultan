package model;

public abstract class Vehicle {

    private String id;
    private String model;
    private int capacity;

    public Vehicle(String id, String model, int capacity) {
        this.id = id;
        this.model = model;
        this.capacity = capacity;
    }

    public abstract String getVehicleType();

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }
}
