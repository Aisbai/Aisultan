import db.DBConnection;
import model.Bus;
import model.Passenger;

import java.sql.*;

public class Main {

    public static void main(String[] args) {

        Connection conn = DBConnection.getConnection();

        if (conn == null) {
            System.out.println("Connection failed");
            return;
        }

        try {
            Bus bus = new Bus("BUS-102", "Almaty - Astana", 60);
            String insertBus = "INSERT INTO bus (bus_number, route, capacity) VALUES (?, ?, ?)";
            PreparedStatement psBus = conn.prepareStatement(insertBus);
            psBus.setString(1, bus.getBusNumber());
            psBus.setString(2, bus.getRoute());
            psBus.setInt(3, bus.getCapacity());
            psBus.executeUpdate();

            Passenger passenger = new Passenger("Genius", "T-9002", 2);
            String insertPassenger = "INSERT INTO passenger (name, ticket_number, bus_id) VALUES (?, ?, ?)";
            PreparedStatement psPassenger = conn.prepareStatement(insertPassenger);
            psPassenger.setString(1, passenger.getName());
            psPassenger.setString(2, passenger.getTicketNumber());
            psPassenger.setInt(3, passenger.getBusId());
            psPassenger.executeUpdate();

            String query = """
                    SELECT p.id, p.name, p.ticket_number, b.bus_number, b.route
                    FROM passenger p
                    JOIN bus b ON p.bus_id = b.id
                    """;

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("Passengers Table:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("ticket_number") + " | " +
                                rs.getString("bus_number") + " | " +
                                rs.getString("route")
                );
            }


            String update = "UPDATE passenger SET name = ? WHERE id = ?";
            PreparedStatement psUpdate = conn.prepareStatement(update);
            psUpdate.setString(1, "Dias");
            psUpdate.setInt(2, 1);
            psUpdate.executeUpdate();


            String delete = "DELETE FROM passenger WHERE id = ?";
            PreparedStatement psDelete = conn.prepareStatement(delete);
            psDelete.setInt(1, 1);
            psDelete.executeUpdate();

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

