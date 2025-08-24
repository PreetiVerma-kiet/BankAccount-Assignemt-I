public class BankAccount {
    // --- Fields ---
    private int accountNumber;
    private double balance;

    // --- Static members ---
    public static String bankName = "XYZ Bank";
    public static final double MIN_BALANCE = 500.0;

    // --- Constructor ---
    public BankAccount(int accountNumber, double openingBalance) {
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    // --- TODO: Implement deposit ---
    public void deposit(double amount) {
        // TODO: allow only positive deposits
    }

    // --- TODO: Implement withdraw ---
    public void withdraw(double amount) {
        // TODO: allow only if balance - amount >= MIN_BALANCE
    }

    // --- Accessors used by tests ---
    public double getBalance() {
        return balance;
    }

    public String getBankName() {
        return bankName;
    }

    // --- Optional: display helper ---
    public void displayAccountDetails() {
        // TODO: print account number, balance, and bank name
    }
}
