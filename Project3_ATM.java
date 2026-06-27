import java.util.Scanner;

class BankAccount {
    private double balance;
    private String owner;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public double getBalance() { return balance; }
    public String getOwner() { return owner; }

    public boolean deposit(double amount) {
        if (amount <= 0) { System.out.println("Invalid deposit amount!"); return false; }
        balance += amount;
        System.out.printf("Deposited: Rs %.2f | New Balance: Rs %.2f%n", amount, balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) { System.out.println("Invalid amount!"); return false; }
        if (amount > balance) { System.out.println("Insufficient funds!"); return false; }
        balance -= amount;
        System.out.printf("Withdrawn: Rs %.2f | New Balance: Rs %.2f%n", amount, balance);
        return true;
    }
}

public class Project3_ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount("User", 5000.00);
        int pin = 1234, choice;

        System.out.println("=== Welcome to DecodeLabs ATM ===");
        System.out.print("Enter PIN: ");
        if (sc.nextInt() != pin) { System.out.println("Wrong PIN! Access Denied."); return; }
        System.out.println("Login Successful! Welcome, " + account.getOwner());

        do {
            System.out.println("\n1. Check Balance\n2. Deposit\n3. Withdraw\n4. Exit");
            System.out.print("Choose: ");
            while (!sc.hasNextInt()) { sc.next(); }
            choice = sc.nextInt();

            switch (choice) {
                case 1: System.out.printf("Balance: Rs %.2f%n", account.getBalance()); break;
                case 2: System.out.print("Amount to deposit: "); account.deposit(sc.nextDouble()); break;
                case 3: System.out.print("Amount to withdraw: "); account.withdraw(sc.nextDouble()); break;
                case 4: System.out.println("Thank you! Goodbye."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
