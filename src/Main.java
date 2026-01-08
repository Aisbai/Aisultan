import java.util.Scanner;
import model.*;
import model.Route;

public class Main {

    private static TransportService service =
            new TransportService("City Transport System");
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=== Transport Management System ===");
        System.out.println("Service: " + service.getName());

        initializeSampleData();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt();

            switch (choice) {
                case 1:
                    addBus();
                    break;
                case 2:
                    addPassenger();
                    break;
                case 3:
                    bookTicket();
                    break;
                case 4:
                    service.displayAllBuses();
                    break;
                case 5:
                    service.displayAllPassengers();
                    break;
                case 6:
                    searchBusByDestination();
                    break;
                case 7:
                    service.displayBusesSortedByCapacity();
                    break;
                case 8:
                    service.displayAvailableBuses();
                    break;
                case 9:
                    System.out.println(service);
                    break;
                case 10:
                    searchPassengerByName();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Add Bus");
        System.out.println("2. Add Passenger");
        System.out.println("3. Book Ticket");
        System.out.println("4. Show All Buses");
        System.out.println("5. Show All Passengers");
        System.out.println("6. Search Bus by Destination");
        System.out.println("7. Sort Buses by Capacity");
        System.out.println("8. Show Available Buses");
        System.out.println("9. Show Service Info");
        System.out.println("10. Search Passenger by Name");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }

    private static int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    private static void initializeSampleData() {
        service.addBus(new Bus("B1", "Volvo", 50,
                new Route("Downtown", "Airport", "08:00")));
        service.addBus(new Bus("B2", "Mercedes", 40,
                new Route("Center", "University", "09:30")));

        service.addPassenger(new Passenger("P1", "John Doe",
                "john@mail.com", "111-111"));
        service.addPassenger(new Passenger("P2", "Jane Smith",
                "jane@mail.com", "222-222"));

        service.bookTicket("P1", "B1");
    }

    private static void addBus() {
        System.out.print("Bus ID: ");
        String id = scanner.nextLine();

        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Capacity: ");
        int capacity = readInt();

        System.out.print("From: ");
        String from = scanner.nextLine();

        System.out.print("To: ");
        String to = scanner.nextLine();

        System.out.print("Departure time: ");
        String time = scanner.nextLine();

        service.addBus(new Bus(id, model, capacity,
                new Route(from, to, time)));

        System.out.println("Bus added.");
    }

    private static void addPassenger() {
        System.out.print("Passenger ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        service.addPassenger(new Passenger(id, name, email, phone));
        System.out.println("Passenger added.");
    }

    private static void bookTicket() {
        System.out.print("Passenger ID: ");
        String pid = scanner.nextLine();

        System.out.print("Bus ID: ");
        String bid = scanner.nextLine();

        if (service.bookTicket(pid, bid)) {
            System.out.println("Ticket booked.");
        }
    }

    private static void searchBusByDestination() {
        System.out.print("Destination: ");
        service.searchBusesByDestination(scanner.nextLine());
    }

    private static void searchPassengerByName() {
        System.out.print("Passenger name: ");
        service.searchPassengersByName(scanner.nextLine());
    }
}

