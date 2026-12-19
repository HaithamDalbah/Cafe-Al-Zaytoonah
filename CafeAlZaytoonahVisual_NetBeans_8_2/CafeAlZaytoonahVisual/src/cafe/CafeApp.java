package cafe;

import javax.swing.*;
import java.awt.*;

public class CafeApp {
    public static void setLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}
    }

    public static void main(String[] args) {
        setLookAndFeel();
        EventQueue.invokeLater(() -> {
            JFrame f = new JFrame("Cafe Al-Zaytoonah - Screens");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
            JLabel label = new JLabel("Cafe Al-Zaytoonah", SwingConstants.CENTER);
            label.setFont(new Font("SansSerif", Font.BOLD, 20));
            panel.add(label);
            JButton staff = new JButton("Staff Login");
            JButton customer = new JButton("Customer Menu & Order");
            JButton cashier = new JButton("Cashier Order & Payment");
            JButton barista = new JButton("Barista & Manager");
            staff.addActionListener(e -> new StaffLogin().setVisible(true));
            customer.addActionListener(e -> new CustomerMenu().setVisible(true));
            cashier.addActionListener(e -> new CashierPayment().setVisible(true));
            barista.addActionListener(e -> new BaristaManager().setVisible(true));
            for (JButton b : new JButton[]{staff, customer, cashier, barista}) panel.add(b);
            f.setContentPane(panel);
            f.setSize(385, 360);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
