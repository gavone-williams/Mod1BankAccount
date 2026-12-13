public class AccountTest {
    public static void main(String[] args) {
        System.out.println("=== Test Case 1: BankAccount ===");
        BankAccount account = new BankAccount();
        account.setFirstName("Jordan");
        account.setLastName("Lee");
        account.setAccountID(101);
        account.deposit(250.00);
        account.withdrawal(50.00);
        account.accountSummary();

        System.out.println("\n=== Test Case 2: CheckingAccount (Normal Withdrawal) ===");
        CheckingAccount checkingOk = new CheckingAccount();
        checkingOk.setFirstName("Taylor");
        checkingOk.setLastName("Kim");
        checkingOk.setAccountID(102);
        checkingOk.setInterestRate(1.5);
        checkingOk.deposit(200.00);
        checkingOk.processWithdrawal(75.00);
        checkingOk.displayAccount();

        System.out.println("\n=== Test Case 3: CheckingAccount (Overdraft) ===");
        CheckingAccount checkingOverdraft = new CheckingAccount();
        checkingOverdraft.setFirstName("Casey");
        checkingOverdraft.setLastName("Patel");
        checkingOverdraft.setAccountID(103);
        checkingOverdraft.setInterestRate(2.0);
        checkingOverdraft.deposit(40.00);
        checkingOverdraft.processWithdrawal(75.00);
        checkingOverdraft.displayAccount();
    }
}