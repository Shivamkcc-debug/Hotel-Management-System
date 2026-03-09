package HotelManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Billing {

    public static void generateBill(int bookingId, int days, double pricePerDay) {
        try {
            double totalAmount = days * pricePerDay;

            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO billing(booking_id, total_days, total_amount, payment_status) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, bookingId);
            ps.setInt(2, days);
            ps.setDouble(3, totalAmount);
            ps.setString(4, "Paid");

            ps.executeUpdate();
            System.out.println("Bill Generated: " + totalAmount);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
