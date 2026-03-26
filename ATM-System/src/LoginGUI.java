import javax.swing.*;

public class LoginGUI {

    public static void main(String[] args) throws Exception {

        ATMService service = new ATMService();

        JFrame frame = new JFrame("ATM Login");

        JLabel accLabel = new JLabel("Account No:");
        accLabel.setBounds(50, 50, 100, 30);

        JTextField accField = new JTextField();
        accField.setBounds(150, 50, 150, 30);

        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setBounds(50, 100, 100, 30);

        JPasswordField pinField = new JPasswordField();
        pinField.setBounds(150, 100, 150, 30);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(120, 150, 100, 30);

        JButton createBtn = new JButton("Create User");
        createBtn.setBounds(100, 200, 130, 30);



        frame.add(accLabel);
        frame.add(accField);
        frame.add(pinLabel);
        frame.add(pinField);
        frame.add(loginBtn);
        frame.add(createBtn);


        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setVisible(true);

        loginBtn.addActionListener(e -> {
            try {
                int acc = Integer.parseInt(accField.getText());
                int pin = Integer.parseInt(new String(pinField.getPassword()));

                User user = service.login(acc, pin);

                if (user != null) {
                    JOptionPane.showMessageDialog(frame, "Login Successful ✅");
                    frame.dispose();
                    new MenuGUI(service, user);
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid Credentials ❌");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error ❌");
            }
        });

        createBtn.addActionListener(e -> {
        new RegisterGUI(service);
});
    }
}
