import java.util.LinkedList;
import java.util.Scanner;
import java.util.Stack;

class BankAccount {
    String accountNumber;
    String username;
    double balance;

    BankAccount(String accountNumber, String username, double balance) {
        this.accountNumber = accountNumber;
        this.username      = username;
        this.balance       = balance;
    }
}

public class BankAccountApp {

    static LinkedList<BankAccount> accounts = new LinkedList<>();

    // ── TASK 3: Transaction History Stack ─────────────────────────────────────
    static Stack<String> transactionHistory = new Stack<>();

    // ── TASK 1 ────────────────────────────────────────────────────────────────

    static void addAccount(String number, String username, double balance) {
        accounts.add(new BankAccount(number, username, balance));
        System.out.println("Account added successfully");
    }

    static void displayAccounts() {
        if (accounts.isEmpty()) { System.out.println("No accounts found."); return; }
        System.out.println("Accounts List:");
        int i = 1;
        for (BankAccount a : accounts) {
            System.out.println(i++ + ". " + a.username + " -- Balance: " + a.balance);
        }
    }

    static BankAccount searchByUsername(String username) {
        for (BankAccount a : accounts) {
            if (a.username.equalsIgnoreCase(username)) return a;
        }
        return null;
    }

    // ── TASK 2 (with Task 3 history integration) ──────────────────────────────

    static void deposit(String username, double amount) {
        BankAccount a = searchByUsername(username);
        if (a == null) { System.out.println("Account not found."); return; }
        a.balance += amount;
        System.out.println("New balance: " + a.balance);

        // Add to transaction history
        String transaction = "Deposit " + amount + " to " + username;
        transactionHistory.push(transaction);
        System.out.println("Transaction recorded: " + transaction);
    }

    static void withdraw(String username, double amount) {
        BankAccount a = searchByUsername(username);
        if (a == null) { System.out.println("Account not found."); return; }
        if (a.balance < amount) { System.out.println("Insufficient funds."); return; }
        a.balance -= amount;
        System.out.println("New balance: " + a.balance);

        // Add to transaction history
        String transaction = "Withdraw " + amount + " from " + username;
        transactionHistory.push(transaction);
        System.out.println("Transaction recorded: " + transaction);
    }

    // ── TASK 3: Bill Payment & History Methods ────────────────────────────────

    static void payBill(String username, double amount, String billType) {
        BankAccount a = searchByUsername(username);
        if (a == null) { System.out.println("Account not found."); return; }
        if (a.balance < amount) { System.out.println("Insufficient funds for bill payment."); return; }
        a.balance -= amount;
        System.out.println("Paid " + billType + " bill: " + amount);
        System.out.println("New balance: " + a.balance);

        // Add to transaction history
        String transaction = "Bill payment: " + billType + " " + amount + " from " + username;
        transactionHistory.push(transaction);
        System.out.println("Transaction recorded: " + transaction);
    }

    static void addTransactionToStack(String transaction) {
        transactionHistory.push(transaction);
        System.out.println("Transaction added: " + transaction);
    }

    static void undoLastTransaction() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions to undo.");
            return;
        }
        String removed = transactionHistory.pop();
        System.out.println("Undo → " + removed + " removed");
    }

    static void displayLastTransaction() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions in history.");
            return;
        }
        System.out.println("Last transaction: " + transactionHistory.peek());
    }

    static void displayAllTransactions() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions in history.");
            return;
        }
        System.out.println("\n--- Transaction History (Most Recent First) ---");
        // Display from top of stack (most recent)
        for (int i = transactionHistory.size() - 1; i >= 0; i--) {
            System.out.println((transactionHistory.size() - i) + ". " + transactionHistory.get(i));
        }
    }

    // ── MENU ──────────────────────────────────────────────────────────────────

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pre-load two accounts so we can test deposit/withdraw right away
        addAccount("001", "Ali",  150000);
        addAccount("002", "Sara", 220000);

        boolean running = true;
        while (running) {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║           BANKING SYSTEM           ║");
            System.out.println("╠════════════════════════════════════╣");
            System.out.println("║  1 -- Add account                  ║");
            System.out.println("║  2 -- Display all accounts         ║");
            System.out.println("║  3 -- Search account by username   ║");
            System.out.println("║  4 -- Deposit money                ║");
            System.out.println("║  5 -- Withdraw money               ║");
            System.out.println("║  6 -- Pay bill                     ║");
            System.out.println("║  7 -- View last transaction        ║");
            System.out.println("║  8 -- Undo last transaction        ║");
            System.out.println("║  9 -- View all transaction history ║");
            System.out.println("║  0 -- Exit                         ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Account number: ");
                    String num = scanner.nextLine();
                    System.out.print("Username: ");
                    String usr = scanner.nextLine();
                    System.out.print("Balance: ");
                    double bal = Double.parseDouble(scanner.nextLine());
                    addAccount(num, usr, bal);
                    break;

                case "2":
                    displayAccounts();
                    break;

                case "3":
                    System.out.print("Enter username: ");
                    BankAccount found = searchByUsername(scanner.nextLine());
                    if (found != null) {
                        System.out.println("Found: " + found.username + " | Account: " + found.accountNumber + " | Balance: " + found.balance);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case "4":
                    System.out.print("Enter username: ");
                    String depUser = scanner.nextLine();
                    System.out.print("Deposit amount: ");
                    double depAmt = Double.parseDouble(scanner.nextLine());
                    deposit(depUser, depAmt);
                    break;

                case "5":
                    System.out.print("Enter username: ");
                    String witUser = scanner.nextLine();
                    System.out.print("Withdraw amount: ");
                    double witAmt = Double.parseDouble(scanner.nextLine());
                    withdraw(witUser, witAmt);
                    break;

                case "6":
                    System.out.print("Enter username: ");
                    String billUser = scanner.nextLine();
                    System.out.print("Enter bill type (Electricity/Water/Internet/etc): ");
                    String billType = scanner.nextLine();
                    System.out.print("Enter bill amount: ");
                    double billAmt = Double.parseDouble(scanner.nextLine());
                    payBill(billUser, billAmt, billType);
                    break;

                case "7":
                    displayLastTransaction();
                    break;

                case "8":
                    undoLastTransaction();
                    break;

                case "9":
                    displayAllTransactions();
                    break;

                case "0":
                    running = false;
                    System.out.println("Thank you for using the banking system!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}