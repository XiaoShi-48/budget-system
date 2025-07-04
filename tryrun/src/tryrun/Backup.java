package tryrun;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Backup {
    private int id;
    private String name;
    private String backupFilePath;

    public Backup(int id, String name, String backupFilePath) {
        this.id = id;
        this.name = name;
        this.backupFilePath = backupFilePath;
    }

    private static final String INCOME_FILE = "IncomeBackup.csv";
    private static final String EXPENSES_FILE = "ExpensesBackup.csv";
    private static final String BUDGET_FILE = "BudgetBackup.csv";
    
    // Backup Income list to CSV file
    public static void backupIncome(ArrayList<Income> incomeList) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(INCOME_FILE))) {
            for (Income income : incomeList) {
                writer.printf("%s,%f,%s%n", income.getDate(), income.getIncome(), income.getCategory());
            }
        }
    }

    // Restore Income list from CSV file
    public static void restoreIncome(ArrayList<Income> incomeList) throws IOException {
        File file = new File(INCOME_FILE);
        if (!file.exists()) return;
        
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 3) {
                    String date = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    String category = parts[2];
                    incomeList.add(new Income(amount, category, date));
                }
            }
        }
    }

    // Backup Expenses list to CSV file
    public static void backupExpenses(ArrayList<Expenses> expensesList) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(EXPENSES_FILE))) {
            for (Expenses expense : expensesList) {
                writer.printf("%s,%f,%s%n", expense.getDate(), expense.getAmount(), expense.getCategory());
            }
        }
    }

    // Restore Expenses list from CSV file
    public static void restoreExpenses(ArrayList<Expenses> expensesList) throws IOException {
        File file = new File(EXPENSES_FILE);
        if (!file.exists()) return;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 3) {
                    String date = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    String category = parts[2];
                    expensesList.add(new Expenses(amount, category, date));
                }
            }
        }
    }

    // Backup Budget list to CSV file
    public static void backupBudget(ArrayList<budgetManagement> budgetList) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BUDGET_FILE))) {
            for (budgetManagement budget : budgetList) {
                writer.printf("%s,%f,%s%n", budget.getDate(), budget.getAmount(), budget.getType());
            }
        }
    }

    // Restore Budget list from CSV file
    public static void restoreBudget(ArrayList<budgetManagement> budgetList) throws IOException {
        File file = new File(BUDGET_FILE);
        if (!file.exists()) return;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 3) {
                    String date = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    String type = parts[2];
                    budgetList.add(new budgetManagement(date, amount, type));
                }
            }
        }
    }
}
