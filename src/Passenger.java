public class Passenger {
    private String name;
    private int age;
    public Passenger(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void displayInfo() {
        System.out.println("Passenger name: " + name + ", Age: " + age);
    }
}
class Passenger {
    private String passengerId;
    private String name;
    private int age;

    public Passenger(String passengerId, String name, int age) {
        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
    }

    // Getters and setters
    public String getPassengerId() { return passengerId; }
    public void setPassengerId(String passengerId) { this.passengerId = passengerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return "Passenger ID: " + passengerId + ", Name: " + name + ", Age: " + age;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Passenger passenger = (Passenger) obj;
        return passengerId.equals(passenger.passengerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(passengerId);
    }
}
class TransportService {
    private List<Bus> buses;
    private List<Passenger> passengers;

    public TransportService() {
        buses = new ArrayList<>();
        passengers = new ArrayList<>();
    }

    // Add a bus
    public void addBus(Bus bus) {
        buses.add(bus);
    }

    // Add a passenger
    public void addPassenger(Passenger passenger) {
        passengers.add(passenger);
    }

    // Filter buses by route
    public List<Bus> filterBusesByRoute(String route) {
        return buses.stream()
                .filter(bus -> bus.getRoute().equalsIgnoreCase(route))
                .collect(Collectors.toList());
    }

    // Search passenger by name
    public Passenger searchPassengerByName(String name) {
        return passengers.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    // Sort passengers by age
    public List<Passenger> sortPassengersByAge() {
        return passengers.stream()
                .sorted(Comparator.comparingInt(Passenger::getAge))
                .collect(Collectors.toList());
    }

    // Display all buses
    public void displayAllBuses() {
        System.out.println("\n=== All Buses ===");
        buses.forEach(Bus::displayInfo);
    }

    // Display all passengers
    public void displayAllPassengers() {
        System.out.println("\n=== All Passengers ===");
        passengers.forEach(System.out::println);
    }
}
