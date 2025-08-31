public class BankAccount {
    // Static variables
    private static String bankName;
    private static int totalAccounts = 0;
    private static double interestRate;

    // Instance variables
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        totalAccounts++; // every new account increases total count
    }

    // Static methods
    public static void setBankName(String name) { bankName = name; }
    public static void setInterestRate(double rate) { interestRate = rate; }
    public static int getTotalAccounts() { return totalAccounts; }
    public static void displayBankInfo() {
        System.out.println("Bank: " + bankName + " | Total Accounts: " + totalAccounts);
    }

    // Instance methods
    public void deposit(double amount) {
        balance += amount;
        System.out.println(accountHolder + " deposited " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(accountHolder + " withdrew " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void calculateInterest() {
        double interest = balance * interestRate / 100;
        System.out.println(accountHolder + " earns interest: " + interest);
    }

    public void displayAccountInfo() {
        System.out.println("Account: " + accountNumber + ", Holder: " + accountHolder + ", Balance: " + balance);
    }

    public static void main(String[] args) {
        // Static setup
        BankAccount.setBankName("Global Bank");
        BankAccount.setInterestRate(5.0);

        // Create accounts
        BankAccount a1 = new BankAccount("A1001", "Alice", 5000);
        BankAccount a2 = new BankAccount("A1002", "Bob", 3000);

        // Show static info (same for all)
        BankAccount.displayBankInfo();

        // Instance operations
        a1.deposit(2000);
        a2.withdraw(1000);

        a1.calculateInterest();
        a2.calculateInterest();

        a1.displayAccountInfo();
        a2.displayAccountInfo();

        // Show static count
        System.out.println("Total accounts created: " + BankAccount.getTotalAccounts());
    }
}
