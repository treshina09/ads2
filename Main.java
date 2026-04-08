import java.util.*;

// ==================== BankAccount Class ====================
class BankAccount {
    String accountNumber;
    String username;
    double balance;

    public BankAccount(String accountNumber, String username, double balance) {
        this.accountNumber = accountNumber;
        this.username = username;
        this.balance = balance;
    }

    @Override
    public String toString() {
        return accountNumber + " | " + username + " -- Balance: " + balance;
    }
}

// ==================== Main Application ====================
public class Main {

    // Logical structures
    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static Stack<String> transactionHistory = new Stack<>();
    static Queue<String> billQueue = new LinkedList<>();
    static Queue<BankAccount> accountRequests = new LinkedList<>();

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Part 2 – Task 6: Physical structure (array with predefined accounts)
        BankAccount[] physicalAccounts = new BankAccount[3];
        physicalAccounts[0] = new BankAccount("ACC001", "Ali", 150000);
        physicalAccounts[1] = new BankAccount("ACC002", "Sara", 220000);
        physicalAccounts[2] = new BankAccount("ACC003", "Dias", 310000);

        System.out.println("=== Task 6: Physical Array of Accounts ===");
        for (BankAccount acc : physicalAccounts) {
            System.out.println(acc);
        }
        System.out.println();

        // Seed some accounts into LinkedList
        accounts.add(new BankAccount("ACC001", "Ali", 150000));
        accounts.add(new BankAccount("ACC002", "Sara", 220000));

        // Part 3 – Mini Banking Menu
        boolean running = true;
        while (running) {
            System.out.println("========== MAIN MENU ==========");
            System.out.println("1 -- Enter Bank");
            System.out.println("2 -- Enter ATM");
            System.out.println("3 -- Admin Area");
            System.out.println("4 -- Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": bankMenu(); break;
                case "2": atmMenu(); break;
                case "3": adminMenu(); break;
                case "4": running = false; System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }

    // ==================== BANK MENU ====================
    static void bankMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1 -- Submit account opening request");
            System.out.println("2 -- Deposit money");
            System.out.println("3 -- Withdraw money");
            System.out.println("4 -- Display all accounts");
            System.out.println("5 -- Search account by username");
            System.out.println("6 -- Add bill payment request");
            System.out.println("7 -- Show transaction history");
            System.out.println("8 -- Undo last transaction");
            System.out.println("9 -- Back to main menu");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": submitAccountRequest(); break;
                case "2": deposit(); break;
                case "3": withdraw(); break;
                case "4": displayAllAccounts(); break;
                case "5": searchByUsername(); break;
                case "6": addBillPayment(); break;
                case "7": showTransactionHistory(); break;
                case "8": undoLastTransaction(); break;
                case "9": back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    // ==================== ATM MENU ====================
    static void atmMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1 -- Balance enquiry");
            System.out.println("2 -- Withdraw");
            System.out.println("3 -- Back to main menu");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": balanceEnquiry(); break;
                case "2": withdraw(); break;
                case "3": back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    // ==================== ADMIN MENU ====================
    static void adminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1 -- View pending account requests");
            System.out.println("2 -- Process next account request");
            System.out.println("3 -- View bill payment queue");
            System.out.println("4 -- Process next bill payment");
            System.out.println("5 -- Back to main menu");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": viewAccountRequests(); break;
                case "2": processAccountRequest(); break;
                case "3": viewBillQueue(); break;
                case "4": processBillPayment(); break;
                case "5": back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    // ==================== TASK 1: Add Account & Display ====================
    static void addAccount(BankAccount acc) {
        accounts.add(acc);
        System.out.println("Account added successfully.");
    }

    static void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("Accounts List:");
        int i = 1;
        for (BankAccount acc : accounts) {
            System.out.println(i++ + ". " + acc.username + " -- Balance: " + acc.balance);
        }
    }

    static void searchByUsername() {
        System.out.print("Enter username to search: ");
        String name = scanner.nextLine().trim();
        for (BankAccount acc : accounts) {
            if (acc.username.equalsIgnoreCase(name)) {
                System.out.println("Found: " + acc);
                return;
            }
        }
        System.out.println("Account not found.");
    }

    // ==================== TASK 2: Deposit & Withdraw ====================
    static void deposit() {
        System.out.print("Enter username: ");
        String name = scanner.nextLine().trim();
        BankAccount acc = findAccount(name);
        if (acc == null) { System.out.println("Account not found."); return; }

        System.out.print("Deposit amount: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            if (amount <= 0) { System.out.println("Amount must be positive."); return; }
            acc.balance += amount;
            String record = "Deposit " + amount + " to " + name;
            transactionHistory.push(record);
            System.out.println("New balance: " + acc.balance);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    static void withdraw() {
        System.out.print("Enter username: ");
        String name = scanner.nextLine().trim();
        BankAccount acc = findAccount(name);
        if (acc == null) { System.out.println("Account not found."); return; }

        System.out.print("Withdraw amount: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            if (amount <= 0) { System.out.println("Amount must be positive."); return; }
            if (acc.balance < amount) { System.out.println("Insufficient funds."); return; }
            acc.balance -= amount;
            String record = "Withdraw " + amount + " from " + name;
            transactionHistory.push(record);
            System.out.println("New balance: " + acc.balance);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    static void balanceEnquiry() {
        System.out.print("Enter username: ");
        String name = scanner.nextLine().trim();
        BankAccount acc = findAccount(name);
        if (acc == null) { System.out.println("Account not found."); return; }
        System.out.println("Balance for " + acc.username + ": " + acc.balance);
    }

    // ==================== TASK 3: Transaction History (Stack) ====================
    static void showTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("Transaction History (top = latest):");
        for (int i = transactionHistory.size() - 1; i >= 0; i--) {
            System.out.println("  " + transactionHistory.get(i));
        }
        System.out.println("Last transaction: " + transactionHistory.peek());
    }

    static void undoLastTransaction() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions to undo.");
            return;
        }
        String removed = transactionHistory.pop();
        System.out.println("Undo → " + removed + " removed");
    }

    // ==================== TASK 4: Bill Payment Queue ====================
    static void addBillPayment() {
        System.out.print("Enter bill name (e.g. Electricity Bill): ");
        String bill = scanner.nextLine().trim();
        billQueue.add(bill);
        System.out.println("Added: " + bill);
    }

    static void viewBillQueue() {
        if (billQueue.isEmpty()) {
            System.out.println("No bills in queue.");
            return;
        }
        System.out.println("Bill Queue:");
        for (String bill : billQueue) {
            System.out.println("  - " + bill);
        }
    }

    static void processBillPayment() {
        if (billQueue.isEmpty()) {
            System.out.println("No bills to process.");
            return;
        }
        String bill = billQueue.poll();
        String record = "Bill payment: " + bill;
        transactionHistory.push(record);
        System.out.println("Processing: " + bill);
        if (!billQueue.isEmpty()) {
            System.out.println("Remaining: " + billQueue.peek());
        } else {
            System.out.println("No remaining bills.");
        }
    }

    // ==================== TASK 5: Account Opening Queue ====================
    static void submitAccountRequest() {
        System.out.print("Enter desired username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Enter initial balance: ");
        try {
            double balance = Double.parseDouble(scanner.nextLine().trim());
            String accNum = "ACC" + String.format("%03d", (accounts.size() + accountRequests.size() + 1));
            BankAccount req = new BankAccount(accNum, username, balance);
            accountRequests.add(req);
            System.out.println("Request submitted for: " + username);
        } catch (NumberFormatException e) {
            System.out.println("Invalid balance.");
        }
    }

    static void viewAccountRequests() {
        if (accountRequests.isEmpty()) {
            System.out.println("No pending account requests.");
            return;
        }
        System.out.println("Pending Requests:");
        for (BankAccount req : accountRequests) {
            System.out.println("  - " + req.username + " (Balance: " + req.balance + ")");
        }
    }

    static void processAccountRequest() {
        if (accountRequests.isEmpty()) {
            System.out.println("No requests to process.");
            return;
        }
        BankAccount req = accountRequests.poll();
        accounts.add(req);
        System.out.println("Account approved and added for: " + req.username);
    }

    // ==================== HELPER ====================
    static BankAccount findAccount(String username) {
        for (BankAccount acc : accounts) {
            if (acc.username.equalsIgnoreCase(username)) return acc;
        }
        return null;
    }
}
