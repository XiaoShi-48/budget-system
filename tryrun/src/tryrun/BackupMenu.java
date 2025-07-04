package tryrun;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class BackupMenu {
    private Backup backup;
    private Scanner input;

    public BackupMenu(Backup backup, Scanner input) {
        this.backup = backup;
        this.input = input;
    }

    public void showMenu(ArrayList<Income> incomeList, ArrayList<Expenses> expensesList, ArrayList<budgetManagement> budgetList) {
        int choice;

        do {
            System.out.println("===== Backup Menu =====");
            System.out.println("1. Backup Income");
            System.out.println("2. Restore Income");
            System.out.println("3. Backup Expenses");
            System.out.println("4. Restore Expenses");
            System.out.println("5. Backup Budget");
            System.out.println("6. Restore Budget");
            System.out.println("7. Return to Main Menu");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    try {
                        Backup.backupIncome(incomeList);
                        System.out.println("Income backed up successfully.");
                    } catch (IOException e) {
                        System.out.println("Failed to back up income: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        Backup.restoreIncome(incomeList);
                        System.out.println("Income restored successfully.");
                    } catch (IOException e) {
                        System.out.println("Failed to restore income: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        Backup.backupExpenses(expensesList);
                        System.out.println("Expenses backed up successfully.");
                    } catch (IOException e) {
                        System.out.println("Failed to back up expenses: " + e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        Backup.restoreExpenses(expensesList);
                        System.out.println("Expenses restored successfully.");
                    } catch (IOException e) {
                        System.out.println("Failed to restore expenses: " + e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        Backup.backupBudget(budgetList);
                        System.out.println("Budget backed up successfully.");
                    } catch (IOException e) {
                        System.out.println("Failed to back up budget: " + e.getMessage());
                    }
                    break;
                case 6:
                    try {
                        Backup.restoreBudget(budgetList);
                        System.out.println("Budget restored successfully.");
                    } catch (IOException e) {
                        System.out.println("Failed to restore budget: " + e.getMessage());
                    }
                    break;
                case 7:
                    System.out.println("Returning to main menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7);
    }
}
