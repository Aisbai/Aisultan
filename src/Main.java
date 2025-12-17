/// в Случае вопроса о том, почему Я ИСПОЛЬЗОВАЛ БИБЛИОТЕКУ, ОСКАР ХАЙМУЛЬДИНОВ В ЛЕРНЕ САМ ЕГО ИСПОЛЬЗОВАЛ
/// Я ПРОСТО ЗАКОЛЕБАЛСЯ, ЧТОБЫ ПОНЯТЬ, КАК СДЕЛАТЬ INPUT НОРМАЛЬНЫЙ.Я решил как он использовать.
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