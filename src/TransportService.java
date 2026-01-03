import java.util.ArrayList;

class TransportService {
    private ArrayList<Bus> buses = new ArrayList<>();
    private ArrayList<Passenger> passengers = new ArrayList<>();

    public void addBus(Bus bus) {
        buses.add(bus);
    }

    public void addPassenger(Passenger passenger) {
        passengers.add(passenger);
    }

    // Filtering
    public void showBusesByRoute(String route) {
        for (Bus b : buses) {
            if (b.getRoute().equalsIgnoreCase(route)) {
                System.out.println(b);
            }
        }
    }

    // Searching
    public void findPassenger(String name) {
        for (Passenger p : passengers) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.println(p);
                return;
            }
        }
        System.out.println("Passenger not found");
    }

    // Sorting (simple bubble sort)
    public void sortPassengersByAge() {
        for (int i = 0; i < passengers.size() - 1; i++) {
            for (int j = 0; j < passengers.size() - 1; j++) {
                if (passengers.get(j).getAge() > passengers.get(j + 1).getAge()) {
                    Passenger temp = passengers.get(j);
                    passengers.set(j, passengers.get(j + 1));
                    passengers.set(j + 1, temp);
                }
            }
        }
    }

    public void showAllBuses() {
        for (Bus b : buses) {
            System.out.println(b);
        }
    }

    public void showAllPassengers() {
        for (Passenger p : passengers) {
            System.out.println(p);
        }
    }
}
