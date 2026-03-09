package HotelManagementSystem;

import javax.swing.*;

public class CustomerForm {

    CustomerForm() {

        JFrame f = new JFrame("Add Customer");
        f.setSize(350, 350);
        f.setLayout(null);

        JTextField name = new JTextField();
        JTextField phone = new JTextField();
        JTextField id = new JTextField();
        JTextField cin = new JTextField();
        JTextField cout = new JTextField();

        JButton btn = new JButton("Save");

        JLabel l1=new JLabel("Name");
        JLabel l2=new JLabel("Phone");
        JLabel l3=new JLabel("ID Proof");
        JLabel l4=new JLabel("Check-In (YYYY-MM-DD)");
        JLabel l5=new JLabel("Check-Out");

        l1.setBounds(20,30,150,25);
        name.setBounds(180,30,130,25);

        l2.setBounds(20,70,150,25);
        phone.setBounds(180,70,130,25);

        l3.setBounds(20,110,150,25);
        id.setBounds(180,110,130,25);

        l4.setBounds(20,150,150,25);
        cin.setBounds(180,150,130,25);

        l5.setBounds(20,190,150,25);
        cout.setBounds(180,190,130,25);

        btn.setBounds(120,240,80,30);

        f.add(l1); f.add(name);
        f.add(l2); f.add(phone);
        f.add(l3); f.add(id);
        f.add(l4); f.add(cin);
        f.add(l5); f.add(cout);
        f.add(btn);

        btn.addActionListener(e -> {
            Customer.addCustomer(
                name.getText(), phone.getText(),
                id.getText(), cin.getText(), cout.getText()
            );
            JOptionPane.showMessageDialog(f, "Customer Added");
        });

        f.setVisible(true);
    }
}