public class TransportService {
    private String serviceName;
    public TransportService(String serviceName) {
        this.serviceName = serviceName;
    }
    public String getServiceName() {
        return serviceName;
    }
    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }
    public void displayInfo() {
        System.out.println("Transport Service: " + serviceName);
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
    }
}
