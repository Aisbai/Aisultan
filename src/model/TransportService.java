package model;

import java.util.ArrayList;
import java.util.List;

public class TransportService {

    private String name;
    private List<Bus> buses;
    private List<Passenger> passengers;

    public TransportService(String name) {
        this.name = name;
        buses = new ArrayList<>();
        passengers = new ArrayList<>();
    }

    public void addBus(Bus bus) {
        buses.add(bus);
    }

    public void addPassenger(Passenger passenger) {
        passengers.add(passenger);
    }

    public boolean bookTicket(String pid, String bid) {
        Passenger p = findPassenger(pid);
        Bus b = findBus(bid);

        if (p == null || b == null) {
            System.out.println("Passenger or bus not found.");
            return false;
        }

        if (!b.addPassenger()) {
            System.out.println("Bus is full.");
            return false;
        }

        p.addTicket();
        return true;
    }

    private Passenger findPassenger(String id) {
        for (Passenger p : passengers) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    private Bus findBus(String id) {
        for (Bus b : buses) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    public void searchBusesByDestination(String dest) {
        boolean found = false;
        for (Bus b : buses) {
            if (b.getRoute().getTo().toLowerCase()
                    .contains(dest.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No buses found.");
        }
    }

    public void searchPassengersByName(String name) {
        for (Passenger p : passengers) {
            if (p.getName().toLowerCase()
                    .contains(name.toLowerCase())) {
                System.out.println(p);
            }
        }
    }

    public void displayBusesSortedByCapacity() {
        for (int i = 0; i < buses.size() - 1; i++) {
            for (int j = i + 1; j < buses.size(); j++) {
                if (buses.get(i).getCapacity() >
                        buses.get(j).getCapacity()) {

                    Bus temp = buses.get(i);
                    buses.set(i, buses.get(j));
                    buses.set(j, temp);
                }
            }
        }

        for (Bus b : buses) {
            System.out.println(b);
        }
    }

    public void displayAvailableBuses() {
        for (Bus b : buses) {
            if (b.hasFreeSeats()) {
                System.out.println(b);
            }
        }
    }

    public void displayAllBuses() {
        for (Bus b : buses) {
            System.out.println(b);
        }
    }

    public void displayAllPassengers() {
        for (Passenger p : passengers) {
            System.out.println(p);
        }
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Service: " + name +
                "\nBuses: " + buses.size() +
                "\nPassengers: " + passengers.size();
    }
}
