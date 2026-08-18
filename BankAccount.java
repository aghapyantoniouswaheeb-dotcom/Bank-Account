
public class BankAccount {
    // 1. Private fields
    private String accountNumber;
    private String ownerName;
    private double balance;
    private int transactionCount;

    // 2. Constructor
    public BankAccount(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.transactionCount = 0; // Starts from 0 automatically
    }

    // 3. Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
        } else {
            balance += amount;
            transactionCount++;
            System.out.println("Deposit successful: " + amount);
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            transactionCount++;
            System.out.println("Withdrawal successful: " + amount);
        }
    }

    // displayAccountInfo method
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Owner: " + ownerName);
        System.out.println("Balance: " + balance);
        System.out.println("Transactions: " + transactionCount);
    }

    // getBalance method
    public double getBalance() {
        return balance;
    }

    // isActive method
    public boolean isActive() {
        return balance > 0;
    }

    // Extra Challenge: Transfer method (30%)
    public void transfer(BankAccount targetAccount, double amount) {
        if (amount <= 0) {
            System.out.println("Transfer failed: Amount must be greater than 0.");
        } else if (this == targetAccount) {
            System.out.println("Transfer failed: Cannot transfer to the same account.");
        } else if (amount > this.balance) {
            System.out.println("Transfer failed: Insufficient balance.");
        } else {
            this.balance -= amount;
            this.transactionCount++;
            targetAccount.deposit(amount); // Deposit to target and handles its transaction count
            System.out.println("Transfer successful: " + amount + " transferred to " + targetAccount.ownerName);
        }
    }
}