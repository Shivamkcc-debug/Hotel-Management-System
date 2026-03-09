package HotelManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Booking {

    public static void bookRoom(int customerId, int roomId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO booking(customer_id, room_id, status) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, customerId);
            ps.setInt(2, roomId);
            ps.setString(3, "Active");

            ps.executeUpdate();
            System.out.println("Room Booked Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
