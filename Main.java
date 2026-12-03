
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.time.LocalDate;

public class Main {

    static ArrayList<String> expenses = new ArrayList<>();
    static ArrayList<Double> amounts = new ArrayList<>();
    static ArrayList<String> categories = new ArrayList<>();
    static ArrayList<String> dates = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);
    static Path file = Path.of("expenses.txt");

    // Save expenses
    static void saveExpenses() {

        ArrayList<String> lines = new ArrayList<>();

        for (int i = 0; i < expenses.size(); i++) {
            lines.add(expenses.get(i) + "|" + amounts.get(i)
                    + "|" + categories.get(i) + "|" + dates.get(i));
        }

        try {
            Files.write(file, lines);
            System.out.println("Expenses saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving expenses!");
        }
    }

    // Load expenses
    static void loadExpenses() {

        if (Files.exists(file)) {

            try {
                for (String line : Files.readAllLines(file)) {

                    String[] data = line.split("\\|", -1);

                    if (data.length == 2 || data.length == 4) {
                        try {
                            double amount = Double.parseDouble(data[1]);

                            if (amount <= 0 || data[0].isEmpty()) {
                                continue;
                            }

                            expenses.add(data[0]);
                            amounts.add(amount);

                            if (data.length == 4) {
                                categories.add(data[2]);
                                dates.add(data[3]);
                            } else {
                                categories.add("Other");
                                dates.add("Unknown");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Skipping invalid expense.");
                        }
                    }
                }

                System.out.println("Previous expenses loaded!");

            } catch (IOException e) {
                System.out.println("Error loading expenses!");
            }
        }
    }

    // Add expense
    static void addExpense() {

        String name;

while (true) {
    System.out.print("Enter expense name: ");
    name = sc.nextLine().trim();

    if (!name.isEmpty() && !name.contains("|")) {
        break;
    } else {
        System.out.println("Invalid name! Please enter a valid expense name.");
    }
}

        System.out.println("\nSelect Category:");
        System.out.println("1. Food");
        System.out.println("2. Transport");
        System.out.println("3. Shopping");
        System.out.println("4. Education");
        System.out.println("5. Other");

        System.out.print("Enter category number: ");
        int choice = Integer.parseInt(sc.nextLine());

        String category;

        switch (choice) {
            case 1: category = "Food"; break;
            case 2: category = "Transport"; break;
            case 3: category = "Shopping"; break;
            case 4: category = "Education"; break;
            case 5: category = "Other"; break;
            default:
                System.out.println("Invalid category!");
                return;
        }

        double amount;

while (true) {
    System.out.print("Enter amount: ");

    try {
        amount = Double.parseDouble(sc.nextLine());

        if (amount > 0) {
            break;
        } else {
            System.out.println("Amount must be greater than zero!");
        }

    } catch (NumberFormatException e) {
        System.out.println("Please enter a valid number!");
    }
}

        

        String date = LocalDate.now().toString();

        expenses.add(name);
        amounts.add(amount);
        categories.add(category);
        dates.add(date);

        saveExpenses();

        System.out.println("Expense added successfully!");
    }

    // View expenses
    static void viewExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\n===== EXPENSE DETAILS =====");

        for (int i = 0; i < expenses.size(); i++) {

            System.out.println("\nExpense: " + expenses.get(i));
            System.out.println("Amount: Rs." + amounts.get(i));
            System.out.println("Category: " + categories.get(i));
            System.out.println("Date: " + dates.get(i));
        }
    }

    // Total expenses
    static void totalExpenses() {

        double total = 0;

        for (double amount : amounts) {
            total += amount;
        }

        System.out.println("Total Expenses: Rs." + total);
    }

    // Search expense
    static void searchExpense() {

        System.out.print("Enter expense name: ");
        String search = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < expenses.size(); i++) {

            if (expenses.get(i).equalsIgnoreCase(search)) {

                System.out.println("Name: " + expenses.get(i));
                System.out.println("Amount: Rs." + amounts.get(i));
                System.out.println("Category: " + categories.get(i));
                System.out.println("Date: " + dates.get(i));

                found = true;
            }
        }

        if (!found) {
            System.out.println("Expense not found.");
        }
    }

    // Delete expense
    static void deleteExpense() {

        viewExpenses();

        if (expenses.isEmpty()) {
            return;
        }

        System.out.print("\nEnter expense number to delete: ");
        int index = Integer.parseInt(sc.nextLine());

        if (index >= 1 && index <= expenses.size()) {

            int i = index - 1;

            expenses.remove(i);
            amounts.remove(i);
            categories.remove(i);
            dates.remove(i);

            saveExpenses();

            System.out.println("Expense deleted!");
        } else {
            System.out.println("Invalid expense number!");
        }
    }

static void monthlyReport() {

    System.out.print("Enter month (YYYY-MM): ");
    String input = sc.nextLine();

    YearMonth selectedMonth;

    try {
        selectedMonth = YearMonth.parse(input);
    } catch (Exception e) {
        System.out.println("Invalid month format!");
        return;
    }

    double total = 0;
    double food = 0;
    double transport = 0;
    double shopping = 0;
    double education = 0;
    double other = 0;

    for (int i = 0; i < expenses.size(); i++) {

        if (dates.get(i).equals("Unknown")) {
            continue;
        }

        LocalDate expenseDate =
                LocalDate.parse(dates.get(i));

        YearMonth expenseMonth =
                YearMonth.from(expenseDate);

        if (expenseMonth.equals(selectedMonth)) {

    double amount = amounts.get(i);
    total += amount;

    System.out.println("\nExpense: " + expenses.get(i));
    System.out.println("Date: " + dates.get(i));
    System.out.println("Category: " + categories.get(i));
    System.out.println("Amount: Rs." + amount);

            switch (categories.get(i)) {

                case "Food":
                    food += amount;
                    break;

                case "Transport":
                    transport += amount;
                    break;

                case "Shopping":
                    shopping += amount;
                    break;

                case "Education":
                    education += amount;
                    break;

                default:
                    other += amount;
            }
        }
    }

    System.out.println("\n===== MONTHLY REPORT =====");
    System.out.println("Month: " + selectedMonth);
    System.out.println("Total Expenses: Rs." + total);

    System.out.println("\nCategory-wise Expenses:");
    System.out.println("Food: Rs." + food);
    System.out.println("Transport: Rs." + transport);
    System.out.println("Shopping: Rs." + shopping);
    System.out.println("Education: Rs." + education);
    System.out.println("Other: Rs." + other);
}


    public static void main(String[] args) {

        loadExpenses();

        int choice;

while (true) {
    System.out.print("Enter your choice: ");

    if (sc.hasNextInt()) {
        choice = sc.nextInt();
        sc.nextLine();

        if (choice >= 1 && choice <= 7) {
            break;
        } else {
            System.out.println("Invalid choice! Enter between 1 and 7.");
        }

    } else {
        System.out.println("Please enter a valid number!");
        sc.nextLine();
    }
}

        do {
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Expenses");
            System.out.println("4. Search Expense");
            System.out.println("5. Delete Expense");
            System.out.println("6. Monthly Expense Report");
System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1: addExpense(); break;
                case 2: viewExpenses(); break;
                case 3: totalExpenses(); break;
                case 4: searchExpense(); break;
                case 5: deleteExpense(); break;
                case 6:
    monthlyReport();
    break;

case 7:
    System.out.println("Thank you!");
    break;
            }

        } while (choice != 7);

        sc.close();
    }
}
