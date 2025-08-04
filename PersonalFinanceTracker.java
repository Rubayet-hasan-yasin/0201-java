import java.util.*;

// Abstraction
abstract class Transaction {
    private double amount;
    private String category;
    private String date;

    public Transaction(double amount, String category, String date) {
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // Encapsulation
    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDate() {
        return date;
    }

    // Polymorphism
    public abstract String generateReport();
}

// Inheritance + Polymorphism
class Income extends Transaction {
    public Income(double amount, String category, String date) {
        super(amount, category, date);
    }

    @Override
    public String generateReport() {
        return "Income | " + getDate() + " | " + getCategory() + " | +" + getAmount();
    }
}

// Inheritance + Polymorphism
class Expense extends Transaction {
    public Expense(double amount, String category, String date) {
        super(amount, category, date);
    }

    @Override
    public String generateReport() {
        return "Expense | " + getDate() + " | " + getCategory() + " | -" + getAmount();
    }
}

public class PersonalFinanceTracker {
    static List<Transaction> transactions = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static double savingGoal = 0;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== Personal Finance Tracker ===");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View All Transactions");
            System.out.println("4. Set Saving Goal");
            System.out.println("5. View Summary");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addTransaction(true);
                case 2 -> addTransaction(false);
                case 3 -> viewTransactions();
                case 4 -> setSavingGoal();
                case 5 -> viewSummary();
                case 6 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 6);
    }

    static void addTransaction(boolean isIncome) {
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        System.out.print("Enter category: ");
        String category = scanner.nextLine();
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        Transaction t = isIncome
                ? new Income(amount, category, date)
                : new Expense(amount, category, date);

        transactions.add(t);
        System.out.println((isIncome ? "Income" : "Expense") + " added.");
    }

    static void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        System.out.println("\n--- All Transactions ---");
        for (Transaction t : transactions) {
            System.out.println(t.generateReport());
        }
    }

    static void setSavingGoal() {
        System.out.print("Enter new saving goal: ");
        savingGoal = scanner.nextDouble();
        System.out.println("Saving goal set to: " + savingGoal);
    }

    static void viewSummary() {
        double totalIncome = 0, totalExpense = 0;
        for (Transaction t : transactions) {
            if (t instanceof Income) totalIncome += t.getAmount();
            else if (t instanceof Expense) totalExpense += t.getAmount();
        }

        double balance = totalIncome - totalExpense;
        System.out.println("\n--- Monthly Summary ---");
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Total Expense: " + totalExpense);
        System.out.println("Balance: " + balance);
        System.out.println("Saving Goal: " + savingGoal);
        System.out.println(balance >= savingGoal
                ? "🎯 Goal Achieved!"
                : "⚠️ Not yet met.");
    }
}
