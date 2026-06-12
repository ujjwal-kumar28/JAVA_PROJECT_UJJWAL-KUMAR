import java.util.Scanner;
import java.util.InputMismatchException;


class Account {
    private double balance;

    public Account(double initialBalance) {
        this.balance = initialBalance;
    }

    // Getter for balance (Encapsulation)
    public double getBalance() {
        return balance;
    }

    
    // Logic for depositing money.
    // Ensures the amount is positive.
    
    public void deposit(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Error: Deposit amount must be greater than zero.");
        }
        balance += amount;
    }

    //     logic for withdrawing money.
    // Throws exceptions for business logic errors.
    
    public void withdraw(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Error: Amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new Exception("Error: Insufficient balance.");
        }
        balance -= amount;
    }
}


// ATM class handles user interaction and authentication.
// Demonstrates: Static variables, control loops, and exception handling.

public class ATM {
    // Step 2: Static PIN for authentication
    private static final int PIN = 1234;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to the Java ATM System ===");
        
        // Step 7: Create objects
        Account userAccount = new Account(2000.0); // Starting balance

        // Step 2: Authentication
        if (!authenticate()) {
            System.out.println("Access Denied. Incorrect PIN.");
            return;
        }

        System.out.println("Access Granted.");
        boolean running = true;

        // Step 3: Interactive While-Loop Menu
        while (running) {
            try {
                displayMenu();
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        handleWithdrawal(userAccount);
                        break;
                    case 2:
                        handleDeposit(userAccount);
                        break;
                    case 3:
                        System.out.printf("Current Balance: $%.2f%n", userAccount.getBalance());
                        break;
                    case 4:
                        System.out.println("Thank you for using the ATM. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1-4.");
                }
            } catch (InputMismatchException e) {
                // Step 6: Handle non-numeric input
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine(); // Clear the invalid input from buffer
            }
        }
    }

    private static boolean authenticate() {
        System.out.print("Enter PIN: ");
        try {
            int enteredPin = scanner.nextInt();
            return enteredPin == PIN;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear buffer
            return false;
        }
    }

    private static void displayMenu() {
        System.out.println("\n1. Withdraw Money");
        System.out.println("2. Deposit Money");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    //  Handles the withdrawal process with custom exception handling.
    private static void handleWithdrawal(Account account) {
        System.out.print("Enter amount to withdraw: ");
        try {
            double amount = scanner.nextDouble();
            account.withdraw(amount); // Calls Account logic
            System.out.println("Transaction successful!");
            System.out.printf("New Balance: $%.2f%n", account.getBalance());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a numeric value for the amount.");
            scanner.nextLine(); // Clear buffer
        } catch (Exception e) {
            // Step 6: Catch business logic errors (insufficient funds, negative values)
            System.out.println(e.getMessage());
        }
    }

    //  Handles the deposit process with custom exception handling.

    private static void handleDeposit(Account account) {
        System.out.print("Enter amount to deposit: ");
        try {
            double amount = scanner.nextDouble();
            account.deposit(amount);
            System.out.println("Deposit successful!");
            System.out.printf("New Balance: $%.2f%n", account.getBalance());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a numeric value for the amount.");
            scanner.nextLine(); // Clear buffer
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}