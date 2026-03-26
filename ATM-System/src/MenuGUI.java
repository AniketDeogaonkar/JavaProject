import javax.swing.*;
import java.util.*;

public class MenuGUI {

    public MenuGUI(ATMService service, User user) {

        JFrame frame = new JFrame("ATM Menu");

        JButton balanceBtn = new JButton("Check Balance");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton statementBtn = new JButton("Mini Statement");
        JButton exitBtn = new JButton("Exit");

        balanceBtn.setBounds(100, 50, 200, 30);
        depositBtn.setBounds(100, 90, 200, 30);
        withdrawBtn.setBounds(100, 130, 200, 30);
        statementBtn.setBounds(100, 170, 200, 30);
        exitBtn.setBounds(100, 210, 200, 30);

        frame.add(balanceBtn);
        frame.add(depositBtn);
        frame.add(withdrawBtn);
        frame.add(statementBtn);
        frame.add(exitBtn);

        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setVisible(true);

        balanceBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(frame, "Balance: " + user.balance)
        );

        depositBtn.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(JOptionPane.showInputDialog("Enter amount"));
                service.deposit(user, amt);
                JOptionPane.showMessageDialog(frame, "Deposited ✅");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error ❌");
            }
        });

        withdrawBtn.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(JOptionPane.showInputDialog("Enter amount"));
                if (service.withdraw(user, amt)) {
                    JOptionPane.showMessageDialog(frame, "Withdraw Successful ✅");
                } else {
                    JOptionPane.showMessageDialog(frame, "Insufficient Balance ❌");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error ❌");
            }
        });

        statementBtn.addActionListener(e -> {
            try {
                ArrayList<String> list = service.getMiniStatement(user);
                String result = String.join("\n", list);
                JOptionPane.showMessageDialog(frame, result);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error ❌");
            }
        });

        exitBtn.addActionListener(e -> frame.dispose());
    }
}
