package model;

public class Bus {
    private int id;
    private String busNumber;
    private String route;
    private int capacity;

    public Bus(String busNumber, String route, int capacity) {
        this.busNumber = busNumber;
        this.route = route;
        this.capacity = capacity;
    }

    public String getBusNumber() { return busNumber; }
    public String getRoute() { return route; }
    public int getCapacity() { return capacity; }
}
