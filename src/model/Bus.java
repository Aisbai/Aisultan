package model;

import java.util.Objects;

public class Bus extends Vehicle {

    private model.Route route;
    private int passengers;

    public Bus(String id, String model, int capacity, model.Route route) {
        super(id, model, capacity);
        this.route = route;
        this.passengers = 0;
    }

    @Override
    public String getVehicleType() {
        return "Bus";
    }

    public boolean hasFreeSeats() {
        return passengers < getCapacity();
    }

    public boolean addPassenger() {
        if (!hasFreeSeats()) {
            return false;
        }
        passengers++;
        return true;
    }

    public model.Route getRoute() {
        return route;
    }

    @Override
    public String toString() {
        return "Bus ID: " + getId() +
                ", Route: " + route +
                ", Seats: " + passengers + "/" + getCapacity();
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Bus bus = (Bus) obj;
        return Objects.equals(getId(), bus.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
    // =====================
}
}
