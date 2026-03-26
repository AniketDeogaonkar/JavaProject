import java.util.*;

public class ATMService {

    ArrayList<User> users;

    public ATMService() throws Exception {
        users = FileUtil.loadUsers();
    }

    public User login(int acc, int pin) {
        for (User u : users) {
            if (u.accountNumber == acc && u.pin == pin) {
                return u;
            }
        }
        return null;
    }

    public void deposit(User u, double amount) throws Exception {
        u.balance += amount;
        FileUtil.saveTransaction(new Transaction(u.accountNumber, "Deposit", amount, u.balance));
        FileUtil.saveUsers(users);
    }

    public boolean withdraw(User u, double amount) throws Exception {
        if (amount <= u.balance) {
            u.balance -= amount;
            FileUtil.saveTransaction(new Transaction(u.accountNumber, "Withdraw", amount, u.balance));
            FileUtil.saveUsers(users);
            return true;
        }
        return false;
    }

    public ArrayList<String> getMiniStatement(User u) throws Exception {
        return FileUtil.getTransactions(u.accountNumber);
    }
}
