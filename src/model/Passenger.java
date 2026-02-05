package model;

public class Passenger {
    private String name;
    private String ticketNumber;
    private int busId;

    public Passenger(String name, String ticketNumber, int busId) {
        this.name = name;
        this.ticketNumber = ticketNumber;
        this.busId = busId;
    }

    public String getName() { return name; }
    public String getTicketNumber() { return ticketNumber; }
    public int getBusId() { return busId; }
}

