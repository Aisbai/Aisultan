import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bus number for first bus: ");
        int busNum1 = sc.nextInt();
        System.out.println("Number of seats for the first bus: ");
        int seats1 = sc.nextInt();
        Bus bus1 = new Bus(busNum1, seats1);

        System.out.println("Bus number for second bus: ");
        int busNum2 = sc.nextInt();
        System.out.println("Number of seats for the second bus: ");
        int seats2 = sc.nextInt();
        Bus bus2 = new Bus(busNum2, seats2);
        System.out.println("Bus Information:");
        bus1.displayInfo();
        bus2.displayInfo();

        if (bus1.getSeats() > bus2.getSeats()) {
            System.out.println("Bus " + bus1.getBusNumber() + " has more seats than " + bus2.getBusNumber());
        } else if (bus1.getSeats() < bus2.getSeats()) {
            System.out.println("Bus " + bus2.getBusNumber() + " has more seats than " + bus1.getBusNumber());
        } else {
            System.out.println("Both buses have the same number of seats.");

        }
        sc.close();
    }
}
public class TransportManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TransportService service = new TransportService();

        // Sample data
        service.addBus(new Bus("B001", "John Doe", 50, "Downtown"));
        service.addBus(new Bus("B002", "Jane Smith", 40, "Uptown"));
        service.addBus(new Bus("B003", "Bob Johnson", 60, "Airport"));

        service.addPassenger(new Passenger("P001", "Alice Brown", 25));
        service.addPassenger(new Passenger("P002", "Charlie Davis", 30));
        service.addPassenger(new Passenger("P003", "Diana Evans", 22));

        while (true) {
            System.out.println("\n=== Transport Management System ===");
            System.out.println("1. Display all buses");
            System.out.println("2. Display all passengers");
            System.out.println("3. Filter buses by route");
            System.out.println("4. Search passenger by name");
            System.out.println("5. Sort passengers by age");
            System.out.println("6. Add new bus");
            System.out.println("7. Add new passenger");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    service.displayAllBuses();
                    break;
                case 2:
                    service.displayAllPassengers();
                    break;
                case 3:
                    System.out.print("Enter route to filter: ");
                    String route = scanner.nextLine();
                    List<Bus> filtered = service.filterBusesByRoute(route);
                    filtered.forEach(Bus::displayInfo);
                    break;
                case 4:
                    System.out.print("Enter passenger name: ");
                    String name = scanner.nextLine();
                    Passenger p = service.searchPassengerByName(name);
                    if (p != null) {
                        System.out.println("Found: " + p);
                    } else {
                        System.out.println("Passenger not found.");
                    }
                    break;
                case 5:
                    List<Passenger> sorted = service.sortPassengersByAge();
                    sorted.forEach(System.out::println);
                    break;
                case 6:
                    System.out.print("Enter Bus ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Driver Name: ");
                    String driver = scanner.nextLine();
                    System.out.print("Enter Capacity: ");
                    int cap = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Route: ");
                    String busRoute = scanner.nextLine();
                    service.addBus(new Bus(id, driver, cap, busRoute));
                    System.out.println("Bus added successfully.");
                    break;
                case 7:
                    System.out.print("Enter Passenger ID: ");
                    String pid = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String pname = scanner.nextLine();
                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    service.addPassenger(new Passenger(pid, pname, age));
                    System.out.println("Passenger added successfully.");
                    break;
                case 8:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}