package HotelManagementSystem;

import javax.swing.*;

public class MainGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Hotel Management System");
        frame.setSize(400, 300);
        frame.setLayout(null);

        JButton b1 = new JButton("Add Customer");
        JButton b2 = new JButton("Book Room");
        JButton b3 = new JButton("Generate Bill");

        b1.setBounds(100, 40, 200, 30);
        b2.setBounds(100, 90, 200, 30);
        b3.setBounds(100, 140, 200, 30);

        frame.add(b1);
        frame.add(b2);
        frame.add(b3);

        b1.addActionListener(e -> new CustomerForm());
        b2.addActionListener(e -> new BookingForm());
        b3.addActionListener(e -> new BillingForm());

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
