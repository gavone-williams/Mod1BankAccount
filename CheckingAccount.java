public class CheckingAccount extends BankAccount {
    private static final double OVERDRAFT_FEE = 30.0;
    private double interestRate;

    public CheckingAccount() {
        super();
        this.interestRate = 0.0;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public void processWithdrawal(double amount) {
        if (amount > 0) {
            this.balance -= amount;
            if (this.balance < 0) {
                this.balance -= OVERDRAFT_FEE;
                System.out.printf("Overdraft occurred! A $%.2f fee has been assessed. Current Balance: $%.2f%n",
                        OVERDRAFT_FEE, this.balance);
            } else {
                System.out.printf("Withdrawal processed. Current Balance: $%.2f%n", this.balance);
            }
        }
    }

    public void displayAccount() {
        accountSummary();
        System.out.printf("Interest Rate: %.2f%%%n", interestRate);
    }
}