
/**
 * Customer
 */
public class Customer {
    private String Name;
    private int pinCode;
    private double balance;
    private String[] transactions;

    public Customer(String Name, double balance, int pinCode) {
        this.balance = balance;
        this.pinCode = pinCode;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public int getPinCode() {
        return pinCode;
    }

    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String[] getTransactions() {
        return transactions;
    }

    public void addTOTransactions(String transactionType, double amount) {
        this.transactions[this.transactions.length - 1] = "Transaction Type: " + transactionType + ", Amount: "
                + amount;
    }

}