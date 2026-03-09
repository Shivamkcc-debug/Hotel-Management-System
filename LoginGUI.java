package HotelManagementSystem;

import javax.swing.*;
import java.sql.*;

public class LoginGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Login");
        frame.setSize(350, 200);
        frame.setLayout(null);

        JLabel l1 = new JLabel("Username:");
        JLabel l2 = new JLabel("Password:");
        JTextField tf1 = new JTextField();
        JPasswordField pf = new JPasswordField();
        JButton btn = new JButton("Login");

        l1.setBounds(30, 30, 80, 25);
        l2.setBounds(30, 70, 80, 25);
        tf1.setBounds(120, 30, 150, 25);
        pf.setBounds(120, 70, 150, 25);
        btn.setBounds(120, 110, 80, 25);

        frame.add(l1); frame.add(l2);
        frame.add(tf1); frame.add(pf);
        frame.add(btn);

        btn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM admin WHERE username=? AND password=?");
                ps.setString(1, tf1.getText());
                ps.setString(2, new String(pf.getPassword()));
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    frame.dispose();
                    MainGUI.main(null);
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid Login");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
