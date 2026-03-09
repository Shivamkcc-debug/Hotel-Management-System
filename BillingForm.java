package HotelManagementSystem;

import javax.swing.*;

public class BillingForm {

    BillingForm() {

        JFrame f = new JFrame("Billing");
        f.setSize(300, 250);
        f.setLayout(null);

        JTextField bid = new JTextField();
        JTextField days = new JTextField();
        JTextField price = new JTextField();
        JButton btn = new JButton("Generate");

        JLabel l1 = new JLabel("Booking ID");
        JLabel l2 = new JLabel("Days");
        JLabel l3 = new JLabel("Price/Day");

        l1.setBounds(30,30,100,25);
        bid.setBounds(140,30,100,25);

        l2.setBounds(30,70,100,25);
        days.setBounds(140,70,100,25);

        l3.setBounds(30,110,100,25);
        price.setBounds(140,110,100,25);

        btn.setBounds(100,160,100,30);

        f.add(l1); f.add(bid);
        f.add(l2); f.add(days);
        f.add(l3); f.add(price);
        f.add(btn);

        btn.addActionListener(e -> {
            Billing.generateBill(
                Integer.parseInt(bid.getText()),
                Integer.parseInt(days.getText()),
                Double.parseDouble(price.getText())
            );
            JOptionPane.showMessageDialog(f, "Bill Generated");
        });

        f.setVisible(true);
    }
}
