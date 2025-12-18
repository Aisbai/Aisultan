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
        this.busNumber= busNumber;
    }
    public void setSeats(int seats) {
        this.seats = seats;
    }
    public void displayInfo() {
        System.out.println("Bus number: " + busNumber + ", Seats: " + seats);
    }
}
