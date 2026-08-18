public class Main {
    public static void main(String[] args) {
        // 1. Create a BankAccount object
        BankAccount account1 = new BankAccount("10001", "Ahmed", 1000);

        // 2. Display the account information
        account1.displayAccountInfo();

        // 3. Deposit 500
        account1.deposit(500);

        // 4. Withdraw 200
        account1.withdraw(200);

        // 5. Try to withdraw 2000
        account1.withdraw(2000);

        // 6. Display the account information again
        account1.displayAccountInfo();

        // 7. Print whether the account is active
        System.out.println("Account Active: " + account1.isActive());

        // --- Testing Extra Challenge (Transfer) ---
        System.out.println("\n--- Testing Transfer Feature ---");
        BankAccount account2 = new BankAccount("10002", "Mohamed", 500);

        // Transfer 300 from Ahmed to Mohamed
        account1.transfer(account2, 300);

        System.out.println("\nAfter Transfer:");
        System.out.print("Ahmed ");
        System.out.println("Balance: " + account1.getBalance());
        System.out.print("Mohamed ");
        System.out.println("Balance: " + account2.getBalance());
    }
}