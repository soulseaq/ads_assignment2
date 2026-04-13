import java.util.Scanner;

class BankAccount {
    String accountNumber;
    String username;
    double balance;

    BankAccount(String accountNumber, String username, double balance) {
        this.accountNumber = accountNumber;
        this.username = username;
        this.balance = balance;
    }
}

//LinkedList
class Node {
    BankAccount data;
    Node next;

    Node(BankAccount data) {
        this.data = data;
        this.next = null;
    }
}

class MyLinkedList {
    Node head;

    void add(BankAccount account) {
        Node newNode = new Node(account);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    boolean isEmpty() {
        return head == null;
    }
}

//  Manual Stack (LIFO)
class StackNode {
    String data;
    StackNode next;

    StackNode(String data) {
        this.data = data;
        this.next = null;
    }
}

class MyStack {
    StackNode top;

    void push(String value) {
        StackNode newNode = new StackNode(value);
        newNode.next = top;
        top = newNode;
    }

    String pop() {
        if (isEmpty()) return null;
        String value = top.data;
        top = top.next;
        return value;
    }

    String peek() {
        if (isEmpty()) return null;
        return top.data;
    }

    boolean isEmpty() {
        return top == null;
    }
}

//Manual Queue for bills (FIFO)
class BillQueueNode {
    String data;
    BillQueueNode next;

    BillQueueNode(String data) {
        this.data = data;
        this.next = null;
    }
}

class MyBillQueue {
    BillQueueNode front;
    BillQueueNode rear;

    void add(String value) {
        BillQueueNode newNode = new BillQueueNode(value);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    String poll() {
        if (isEmpty()) return null;
        String value = front.data;
        front = front.next;
        if (front == null) rear = null;
        return value;
    }

    String peek() {
        if (isEmpty()) return null;
        return front.data;
    }

    boolean isEmpty() {
        return front == null;
    }
}


class AccountQueueNode {
    BankAccount data;
    AccountQueueNode next;

    AccountQueueNode(BankAccount data) {
        this.data = data;
        this.next = null;
    }
}

class MyAccountQueue {
    AccountQueueNode front;
    AccountQueueNode rear;

    void add(BankAccount account) {
        AccountQueueNode newNode = new AccountQueueNode(account);
        if (rear == null) {
            front = newNode;
            rear  = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    BankAccount poll() {
        if (isEmpty()) return null;
        BankAccount account = front.data;
        front = front.next;
        if (front == null) rear = null;
        return account;
    }

    boolean isEmpty() {
        return front == null;
    }
}



public class BankingApp {

    static MyLinkedList accounts = new MyLinkedList();
    static MyStack transactionHistory = new MyStack();
    static MyBillQueue billQueue = new MyBillQueue();
    static MyAccountQueue accountRequests = new MyAccountQueue();

    static Scanner scanner = new Scanner(System.in);

    // task1
    static void addAccount(String number, String username, double balance) {
        accounts.add(new BankAccount(number, username, balance));
        System.out.println("Account added successfully");
    }

    static void displayAccounts() {
        if (accounts.isEmpty()) { System.out.println("No accounts found."); return; }
        System.out.println("Accounts List:");
        int i = 1;
        Node current = accounts.head;
        while (current != null) {
            System.out.println(i++ + ". " + current.data.username + " -- Balance: " + current.data.balance);
            current = current.next;
        }
    }

    static BankAccount searchByUsername(String username) {
        Node current = accounts.head;
        while (current != null) {
            if (current.data.username.equalsIgnoreCase(username)) return current.data;
            current = current.next;
        }
        return null;
    }

    // task2
    static void deposit(String username, double amount) {
        BankAccount a = searchByUsername(username);
        if (a == null) { System.out.println("Account not found."); return; }
        a.balance += amount;
        transactionHistory.push("Deposit " + amount + " to " + username);
        System.out.println("New balance: " + a.balance);
    }

    static void withdraw(String username, double amount) {
        BankAccount a = searchByUsername(username);
        if (a == null) { System.out.println("Account not found."); return; }
        if (a.balance < amount) { System.out.println("Insufficient funds."); return; }
        a.balance -= amount;
        transactionHistory.push("Withdraw " + amount + " from " + username);
        System.out.println("New balance: " + a.balance);
    }

    // task3
    static void showLastTransaction() {
        if (transactionHistory.isEmpty()) { System.out.println("No transactions yet."); return; }
        System.out.println("Last transaction: " + transactionHistory.peek());
    }

    static void undoLastTransaction() {
        if (transactionHistory.isEmpty()) { System.out.println("Nothing to undo."); return; }
        System.out.println("Undo → " + transactionHistory.pop() + " removed");
    }

    static void showAllTransactions() {
        if (transactionHistory.isEmpty()) { System.out.println("No transactions yet."); return; }
        System.out.println("Transaction History (newest first):");
        StackNode current = transactionHistory.top;
        while (current != null) {
            System.out.println("  - " + current.data);
            current = current.next;
        }
    }

    // task4
    static void addBill(String billName) {
        billQueue.add(billName);
        System.out.println("Added: " + billName);
    }

    static void processNextBill() {
        if (billQueue.isEmpty()) { System.out.println("No bills in queue."); return; }
        System.out.println("Processing: " + billQueue.poll());
        if (billQueue.isEmpty()) System.out.println("All bills processed.");
        else System.out.println("Remaining: " + billQueue.peek());
    }

    static void displayBillQueue() {
        if (billQueue.isEmpty()) { System.out.println("Bill queue is empty."); return; }
        System.out.println("Bill Queue:");
        BillQueueNode current = billQueue.front;
        while (current != null) {
            System.out.println("  - " + current.data);
            current = current.next;
        }
    }

    // task5
    static void submitAccountRequest(String number, String username, double balance) {
        accountRequests.add(new BankAccount(number, username, balance));
        System.out.println("Request submitted for: " + username);
    }

    static void processNextAccountRequest() {
        if (accountRequests.isEmpty()) { System.out.println("No pending requests."); return; }
        BankAccount a = accountRequests.poll();
        accounts.add(a);
        System.out.println("Account approved and added: " + a.username);
    }

    static void displayPendingRequests() {
        if (accountRequests.isEmpty()) { System.out.println("No pending requests."); return; }
        System.out.println("Pending Requests:");
        AccountQueueNode current = accountRequests.front;
        while (current != null) {
            System.out.println("  - " + current.data.username);
            current = current.next;
        }
    }

    // task6
    static void runTask6() {
        BankAccount[] arr = new BankAccount[3];
        arr[0] = new BankAccount("001", "Ali",  150000);
        arr[1] = new BankAccount("002", "Sara", 220000);
        arr[2] = new BankAccount("003", "John", 300000);

        System.out.println("\n--- Task 6: Array of BankAccounts ---");
        for (BankAccount a : arr) {
            System.out.println(a.accountNumber + " | " + a.username + " -- Balance: " + a.balance);
        }
    }

    public static void main(String[] args) {

        runTask6();

        addAccount("001", "Ali",  150000);
        addAccount("002", "Sara", 220000);

        boolean running = true;
        while (running) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1 -- Add account");
            System.out.println("2 -- Display all accounts");
            System.out.println("3 -- Search account by username");
            System.out.println("4 -- Deposit money");
            System.out.println("5 -- Withdraw money");
            System.out.println("6 -- Show last transaction");
            System.out.println("7 -- Undo last transaction");
            System.out.println("8 -- Show all transactions");
            System.out.println("9  -- Add bill to queue");
            System.out.println("10 -- Process next bill");
            System.out.println("11 -- Display bill queue");
            System.out.println("12 -- Submit account request");
            System.out.println("13 -- Process next account request");
            System.out.println("14 -- Display pending requests");
            System.out.println("0  -- Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    System.out.print("Account number: "); String num = scanner.nextLine();
                    System.out.print("Username: ");       String usr = scanner.nextLine();
                    System.out.print("Balance: ");        double bal = Double.parseDouble(scanner.nextLine());
                    addAccount(num, usr, bal);
                    break;

                case "2":
                    displayAccounts();
                    break;

                case "3":
                    System.out.print("Enter username: ");
                    BankAccount found = searchByUsername(scanner.nextLine());
                    if (found != null) System.out.println("Found: " + found.username + " | Balance: " + found.balance);
                    else System.out.println("Account not found.");
                    break;

                case "4":
                    System.out.print("Enter username: ");  String depUser = scanner.nextLine();
                    System.out.print("Deposit amount: ");  double depAmt  = Double.parseDouble(scanner.nextLine());
                    deposit(depUser, depAmt);
                    break;

                case "5":
                    System.out.print("Enter username: ");  String witUser = scanner.nextLine();
                    System.out.print("Withdraw amount: "); double witAmt  = Double.parseDouble(scanner.nextLine());
                    withdraw(witUser, witAmt);
                    break;

                case "6":
                    showLastTransaction();
                    break;

                case "7":
                    undoLastTransaction();
                    break;

                case "8":
                    showAllTransactions();
                    break;

                case "9":
                    System.out.print("Bill name: ");
                    addBill(scanner.nextLine());
                    break;

                case "10":
                    processNextBill();
                    break;

                case "11":
                    displayBillQueue();
                    break;

                case "12":
                    System.out.print("Account number: "); String reqNum = scanner.nextLine();
                    System.out.print("Username: ");       String reqUsr = scanner.nextLine();
                    System.out.print("Balance: ");        double reqBal = Double.parseDouble(scanner.nextLine());
                    submitAccountRequest(reqNum, reqUsr, reqBal);
                    break;

                case "13":
                    processNextAccountRequest();
                    break;

                case "14":
                    displayPendingRequests();
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
