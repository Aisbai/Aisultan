import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TransportService service = new TransportService();

        service.addBus(new Bus("B1", 40, "Center"));
        service.addBus(new Bus("B2", 50, "Airport"));

        service.addPassenger(new Passenger("Alice", 22));
        service.addPassenger(new Passenger("Bob", 30));

        System.out.println("1 - Show buses");
        System.out.println("2 - Show passengers");
        System.out.println("3 - Filter buses by route");
        System.out.println("4 - Find passenger");
        System.out.println("5 - Sort passengers by age");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            service.showAllBuses();
        } else if (choice == 2) {
            service.showAllPassengers();
        } else if (choice == 3) {
            System.out.print("Route: ");
            String route = scanner.nextLine();
            service.showBusesByRoute(route);
        } else if (choice == 4) {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            service.findPassenger(name);
        } else if (choice == 5) {
            service.sortPassengersByAge();
            service.showAllPassengers();
        }

        scanner.close();
    }
}
