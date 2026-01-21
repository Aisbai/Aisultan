import model.Bus;

import java.sql.*;

public class BusDAO {

    public void addBus(Bus bus) {
        String sql = "INSERT INTO bus (bus_number, seats) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bus.getBusNumber());
            ps.setInt(2, bus.getSeats());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getAllBuses() {
        String sql = "SELECT * FROM bus";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        "Bus number: " + rs.getInt("bus_number") +
                                ", Seats: " + rs.getInt("seats")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateSeats(int busNumber, int newSeats) {
        String sql = "UPDATE bus SET seats = ? WHERE bus_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, newSeats);
            ps.setInt(2, busNumber);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBus(int busNumber) {
        String sql = "DELETE FROM bus WHERE bus_number = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, busNumber);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

