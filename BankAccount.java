public class BankAccount {
    private String firstName;
    private String lastName;
    private int accountID;
    protected double balance;

    public BankAccount() {
        this.balance = 0.0;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAccountID() {
        return accountID;
    }

    public void setAccountID(int accountID) {
        this.accountID = accountID;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdrawal(double amount) {
        if (amount > 0) {
            balance -= amount;
        }
    }

    public void accountSummary() {
        System.out.printf("Account ID: %d | Name: %s %s | Balance: $%.2f%n",
                accountID, firstName, lastName, balance);
    }
}