import java.util.Scanner;

// This class holds all the details of a bank account
class BankAccount {

    private String ownerName;
    private double balance;

    // When a new account is created, we set the name and starting balance
    public BankAccount(String ownerName, double startingBalance) {
        this.ownerName = ownerName;
        this.balance = startingBalance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    // Add money to the account
    public void deposit(double amount) {
        balance += amount;
    }

    // Remove money from the account (only if enough balance exists)
    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false; // not enough money
        }
        balance -= amount;
        return true;
    }
}

// This class represents the ATM machine itself
class ATM {

    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }

    // Check the current balance
    public void checkBalance() {
        System.out.println("\n--- Account Balance ---");
        System.out.println("Account Holder : " + account.getOwnerName());
        System.out.printf("Current Balance: Rs. %.2f\n", account.getBalance());
        System.out.println("-----------------------");
    }

    // Deposit money into the account
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Please enter a positive value.");
            return;
        }
        account.deposit(amount);
        System.out.printf("Rs. %.2f deposited successfully!\n", amount);
        System.out.printf("New Balance: Rs. %.2f\n", account.getBalance());
    }

    // Withdraw money from the account
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Please enter a positive value.");
            return;
        }

        boolean success = account.withdraw(amount);

        if (success) {
            System.out.printf("Rs. %.2f withdrawn successfully!\n", amount);
            System.out.printf("Remaining Balance: Rs. %.2f\n", account.getBalance());
        } else {
            System.out.println("Sorry, insufficient balance!");
            System.out.printf("Your current balance is only Rs. %.2f\n", account.getBalance());
        }
    }
}

// This is the main class where the ATM menu runs
public class ATMInterface {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Set up a sample account (in a real app, this would come from a database)
        BankAccount myAccount = new BankAccount("Rahul Sharma", 15000.00);
        ATM atm = new ATM(myAccount);

        System.out.println("=================================");
        System.out.println("     Welcome to SecureBank ATM  ");
        System.out.println("=================================");

        // Ask for PIN verification (simple demo)
        System.out.print("Enter your 4-digit PIN: ");
        String pin = input.next();

        if (!pin.equals("1234")) { // hardcoded PIN for demo
            System.out.println("Incorrect PIN! Access denied.");
            return;
        }

        System.out.println("PIN verified! Welcome, " + myAccount.getOwnerName() + "!\n");

        int choice;

        // Keep showing the menu until the user chooses to exit
        do {
            System.out.println("\n===== ATM Menu =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("====================");
            System.out.print("Enter your choice (1-4): ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: Rs. ");
                    double depositAmount = input.nextDouble();
                    atm.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: Rs. ");
                    double withdrawAmount = input.nextDouble();
                    atm.withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("\nThank you for using SecureBank ATM.");
                    System.out.println("Please take your card. Have a great day!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 4.");
            }

        } while (choice != 4);

        input.close();
    }
}
