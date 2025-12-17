///  Тут в общем количество сидений и номер автобуса. Я немного не понял сначала как сделать getters and setters
/// Но вроде стало всё понятно лишь после просмотра тех видосов
public class Bus {
    private int busNumber;
    private int seats;
    public Bus(int busNumber, int seats) {
        this.busNumber = busNumber;
        this.seats = seats;
    }
    public int getBusNumber() {
        return busNumber;
    }
    public int getSeats() {
        return seats;
    }
    public void setBusNumber(int busNumber) {
        this.busNumber = busNumber;
    }
    public void setSeats(int seats) {
        this.seats = seats;
    }
    public void displayInfo() {
        System.out.println("Bus number: " + busNumber + ", Seats: " + seats);
    }
}
