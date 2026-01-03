public class Bus {
    private int busNumber;
    private int seats;
    public Bus(int busNumber, int seats) {
        this.busNumber = busNumber;
        this.seats = seats;
    }
    public int getBusNumber() {
        return busNumber;
    }
    public int getSeats() {
        return seats;
    }
    public void setBusNumber(int busNumber) {
        this.busNumber= busNumber;
    }
    public void setSeats(int seats) {
        this.seats = seats;
    }
    public void displayInfo() {
        System.out.println("Bus number: " + busNumber + ", Seats: " + seats);
    }
}
class Bus extends Vehicle {
    private String route;

    public Bus(String vehicleId, String driverName, int capacity, String route) {
        super(vehicleId, driverName, capacity);
        this.route = route;
    }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    @Override
    public void displayInfo() {
        System.out.println("Bus [ID: " + getVehicleId() + ", Driver: " + getDriverName() +
                ", Capacity: " + getCapacity() + ", Route: " + route + "]");
    }

    @Override
    public String toString() {
        return super.toString() + ", Route: " + route;
    }
}
