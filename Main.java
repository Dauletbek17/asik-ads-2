import java.util.*;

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
        return "Acc: " + accountNumber + " | User: " + username + " | Balance: " + balance;
    }
}

public class Main {
    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static Stack<String> transactionHistory = new Stack<>();
    static Queue<String> billQueue = new LinkedList<>();
    static Queue<BankAccount> accountRequests = new LinkedList<>();

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        BankAccount[] initialData = new BankAccount[3];
        initialData[0] = new BankAccount("101", "Ali", 150000);
        initialArraySetup(initialData);

        System.out.println("System initialized with physical array data.");
        runMainMenu();
    }

    static void initialArraySetup(BankAccount[] data) {
        data[1] = new BankAccount("102", "Sara", 220000);
        data[2] = new BankAccount("103", "Ivan", 50000);
        Collections.addAll(accounts, data);
    }

    static void runMainMenu() {
        while (true) {
            System.out.println("\n=== BANKING SYSTEM ===");
            System.out.println("1. Bank Menu (Requests & Deposits)");
            System.out.println("2. ATM Menu (Balance & Undo)");
            System.out.println("3. Admin Area (Process Queues)");
            System.out.println("4. Exit");
            System.out.print("Select option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> bankMenu();
                    case 2 -> atmMenu();
                    case 3 -> adminMenu();
                    case 4 -> {
                        System.out.println("Exiting system...");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    static void bankMenu() {
        System.out.println("\n[ BANK MENU ]");
        System.out.println("1. Submit Account Request");
        System.out.println("2. Deposit Money");
        System.out.println("3. Add Bill to Queue");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();
            accountRequests.add(new BankAccount("PENDING", name, 0)); // Task 5
            System.out.println("Request submitted to Admin queue.");
        } else if (choice == 2) {
            System.out.print("Enter username: ");
            String name = scanner.nextLine();
            for (BankAccount acc : accounts) {
                if (acc.username.equalsIgnoreCase(name)) {
                    System.out.print("Amount to deposit: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    acc.balance += amount; // Task 2
                    transactionHistory.push("Deposited " + amount + " to " + name); // Task 3
                    System.out.println("Success! New balance: " + acc.balance);
                    return;
                }
            }
            System.out.println("User not found.");
        } else if (choice == 3) {
            System.out.print("Enter bill name: ");
            billQueue.add(scanner.nextLine()); // Task 4
            System.out.println("Bill added to payment queue.");
        }
    }
    static void atmMenu() {
        System.out.println("\n[ ATM MENU ]");
        System.out.println("1. View My Balance");
        System.out.println("2. View Last Action (Peek)");
        System.out.println("3. Undo Last Action (Pop)");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            for (BankAccount acc : accounts) System.out.println(acc); // Task 1
        } else if (choice == 2) {
            if (!transactionHistory.isEmpty())
                System.out.println("Last action: " + transactionHistory.peek());
            else System.out.println("No history.");
        } else if (choice == 3) {
            if (!transactionHistory.isEmpty())
                System.out.println("Undone: " + transactionHistory.pop());
            else System.out.println("Nothing to undo.");
        }
    }
    static void adminMenu() {
        System.out.println("\n[ ADMIN AREA ]");
        System.out.println("1. Process Next Account Request (FIFO)");
        System.out.println("2. Process Next Bill (FIFO)");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            if (!accountRequests.isEmpty()) {
                BankAccount newAcc = accountRequests.poll(); // Task 5
                newAcc.accountNumber = "10" + (accounts.size() + 1);
                accounts.add(newAcc);
                System.out.println("Account created for " + newAcc.username);
            } else System.out.println("No pending requests.");
        } else if (choice == 2) {
            if (!billQueue.isEmpty())
                System.out.println("Paid bill: " + billQueue.poll()); // Task 4
            else System.out.println("No bills to pay.");
        }
    }
}