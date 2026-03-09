package HotelManagementSystem;

import javax.swing.*;

public class BookingForm {

    BookingForm() {

        JFrame f = new JFrame("Book Room");
        f.setSize(300, 200);
        f.setLayout(null);

        JTextField cid = new JTextField();
        JTextField rid = new JTextField();
        JButton btn = new JButton("Book");

        JLabel l1 = new JLabel("Customer ID");
        JLabel l2 = new JLabel("Room ID");

        l1.setBounds(30,30,100,25);
        cid.setBounds(140,30,100,25);

        l2.setBounds(30,70,100,25);
        rid.setBounds(140,70,100,25);

        btn.setBounds(100,120,80,30);

        f.add(l1); f.add(cid);
        f.add(l2); f.add(rid);
        f.add(btn);

        btn.addActionListener(e -> {
            Booking.bookRoom(
                Integer.parseInt(cid.getText()),
                Integer.parseInt(rid.getText())
            );
            JOptionPane.showMessageDialog(f, "Room Booked");
        });

        f.setVisible(true);
    }
}
