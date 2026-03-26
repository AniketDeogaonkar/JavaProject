// import java.io.BufferedWriter;
// import java.io.FileWriter;
import javax.swing.*;

public class RegisterGUI {

    public RegisterGUI(ATMService service) {

        JFrame frame = new JFrame("Create User");

        JLabel nameLabel = new JLabel("Name:");
        JLabel accLabel = new JLabel("Account No:");
        JLabel pinLabel = new JLabel("PIN:");
        JLabel balLabel = new JLabel("Balance:");

        JTextField nameField = new JTextField();
        JTextField accField = new JTextField();
        JTextField pinField = new JTextField();
        JTextField balField = new JTextField();

        JButton createBtn = new JButton("Create");

        nameLabel.setBounds(50, 50, 100, 30);
        nameField.setBounds(150, 50, 150, 30);

        accLabel.setBounds(50, 90, 100, 30);
        accField.setBounds(150, 90, 150, 30);

        pinLabel.setBounds(50, 130, 100, 30);
        pinField.setBounds(150, 130, 150, 30);

        balLabel.setBounds(50, 170, 100, 30);
        balField.setBounds(150, 170, 150, 30);

        createBtn.setBounds(120, 220, 120, 30);

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(accLabel);
        frame.add(accField);
        frame.add(pinLabel);
        frame.add(pinField);
        frame.add(balLabel);
        frame.add(balField);
        frame.add(createBtn);

        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setVisible(true);

        // Create Button Logic
        createBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int acc = Integer.parseInt(accField.getText());
                int pin = Integer.parseInt(pinField.getText());
                double balance = Double.parseDouble(balField.getText());

                if (balance < 500) {
                    JOptionPane.showMessageDialog(frame, "Minimum balance must be 500 ❌");
                    return;
                }

               // Add user to memory
                User newUser = new User(name, acc, pin, balance);
                service.users.add(newUser);

                // Save all users
                FileUtil.saveUsers(service.users);


                JOptionPane.showMessageDialog(frame, "User Created Successfully ✅\nNow login from Login Page");

                frame.dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, ex);
            }
        });
    }
}
