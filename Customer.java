package HotelManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Customer {

    public static void addCustomer(
        String name, String phone, String idProof,
        String checkIn, String checkOut
    ) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO customer(name, phone, id_proof, check_in, check_out) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, idProof);
            ps.setString(4, checkIn);
            ps.setString(5, checkOut);

            ps.executeUpdate();
            System.out.println("Customer Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
