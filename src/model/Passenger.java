package model;

public class Passenger {

    private String id;
    private String name;
    private String email;
    private String phone;
    private int tickets;

    public Passenger(String id, String name,
                     String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.tickets = 0;
    }

    public void addTicket() {
        tickets++;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Passenger ID: " + id +
                ", Name: " + name +
                ", Tickets: " + tickets;
    }
}

