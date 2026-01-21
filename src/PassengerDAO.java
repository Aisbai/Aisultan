import model.Passenger;

import java.sql.*;

public class PassengerDAO {

    public void addPassenger(Passenger passenger) {
        String sql = "INSERT INTO passenger (name, age) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, passenger.getName());
            ps.setInt(2, passenger.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getAllPassengers() {
        String sql = "SELECT * FROM passenger";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        "Passenger: " + rs.getString("name") +
                                ", Age: " + rs.getInt("age")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePassenger(int id) {
        String sql = "DELETE FROM passenger WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
