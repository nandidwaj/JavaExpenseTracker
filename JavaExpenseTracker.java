import java.util.ArrayList;
import java.util.Scanner;

class Transaction {
    String type;
    String category;
    double amount;

    Transaction(String type, String category, double amount) {
        this.type = type;
        this.category = category;
        this.amount = amount;
    }

    void display() {
        System.out.println(type + " | " + category + " | ₹" + amount);
    }
}

public class ExpenseTracker {
    static ArrayList<Transaction> transactions = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addTransaction() {
        System.out.print("Enter type (Income/Expense): ");
        String type = sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        transactions.add(new Transaction(type, category, amount));
        System.out.println("Transaction added successfully!");
    }

    public static void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\nTransaction History:");
        for (Transaction t : transactions) {
            t.display();
        }
    }

    public static void viewBalance() {
        double balance = 0;

        for (Transaction t : transactions) {
            if (t.type.equalsIgnoreCase("Income")) {
                balance += t.amount;
            } else {
                balance -= t.amount;
            }
        }

        System.out.println("Current Balance: ₹" + balance);
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Personal Finance Tracker ===");
            System.out.println("1. Add Transaction");
            System.out.println("2. View Transactions");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addTransaction();
                    break;
                case 2:
                    viewTransactions();
                    break;
                case 3:
                    viewBalance();
                    break;
                case 4:
                    System.out.println("Exiting application...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}