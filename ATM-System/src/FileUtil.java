import java.io.*;
import java.util.*;

public class FileUtil {

    public static ArrayList<User> loadUsers() throws Exception {
        ArrayList<User> users = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("data/users.txt"));
        String line;

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");

            users.add(new User(
                    data[0],
                    Integer.parseInt(data[1]),
                    Integer.parseInt(data[2]),
                    Double.parseDouble(data[3])
            ));
        }
        br.close();
        return users;
    }

    public static void saveUsers(ArrayList<User> users) throws Exception {
        BufferedWriter bw = new BufferedWriter(new FileWriter("data/users.txt"));

        for (User u : users) {
            bw.write(u.name + "," + u.accountNumber + "," + u.pin + "," + u.balance);
            bw.newLine();
        }
        bw.close();
    }

    public static void saveTransaction(Transaction t) throws Exception {
        BufferedWriter bw = new BufferedWriter(new FileWriter("data/transactions.txt", true));

        bw.write(t.accountNumber + "," + t.type + "," + t.amount + "," + t.balanceAfter);
        bw.newLine();

        bw.close();
    }

    public static ArrayList<String> getTransactions(int accNo) throws Exception {
        ArrayList<String> list = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("data/transactions.txt"));
        String line;

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");

            if (Integer.parseInt(data[0]) == accNo) {
                list.add("Type: " + data[1] +
                        " | Amount: " + data[2] +
                        " | Balance: " + data[3]);
            }
        }
        br.close();
        return list;
    }
}
