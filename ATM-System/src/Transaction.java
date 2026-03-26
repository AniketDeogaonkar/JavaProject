public class Transaction {
    int accountNumber;
    String type;
    double amount;
    double balanceAfter;

    public Transaction(int accountNumber, String type, double amount, double balanceAfter) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }
}
