package tryrun;

import java.util.*;
import java.io.*;

public class ConsoleApp 
{
    public static void main(String[] args) throws FileNotFoundException
    {
        Scanner input = new Scanner(System.in);
        UserAuth userAuth = new UserAuth();
        ReminderManager reminderManager = new ReminderManager();
        ReminderMenu reminderMenu = new ReminderMenu(reminderManager, input);
     
        // Initialise with a default backup file path
        Backup backup = new Backup(0, "", "default_backup.txt");
        BackupMenu backupMenu = new BackupMenu(backup, input);
        
        ArrayList<Expenses> expensesList = new ArrayList<>();
        ArrayList<Income> incomeList = new ArrayList<>();
        Transaction transaction = new Transaction(expensesList, incomeList, input);
        
        ArrayList<budgetCall> budgetList = new ArrayList<>();

        while (true) 
        {
            System.out.println("1. Register\n2. Login\n3. Exit");
            System.out.print("Please enter your choice: ");
            int choice = input.nextInt();

            switch (choice) 
            {
                case 1:
                    userAuth.register();
                    break;
                case 2:
                    if (userAuth.isLogIn()) 
                    {
                    	System.out.println("You are already logged in.");
                    } else {
                        userAuth.login();
                    }

                    if (userAuth.isLogIn()) 
                    {
                        while (true) 
                        {
                            System.out.println("1. Income/Expenses\n2. Budget Management\n3. Financial Reports\n4. Reminder\n5. Backup Files\n6. Logout");
                            System.out.print("Enter your choice: ");
                            int choice2 = input.nextInt();

                            switch (choice2) 
                            {
                                case 1:
                                    transaction.showMenu();
                                    break;
                                case 2:
                                	budgetCall.budgetMenu(budgetList);
                                    break;
                                case 3:
                                	FinancialReport.main(null); // Call the FinancialReport class
                                    break;
                                case 4:
                                	reminderMenu.showMenu();
                                    break;
                                case 5:
                                	 backupMenu.showMenu(incomeList, expensesList, null);
                                    break;
                                case 6:
                                	userAuth.logOut();
                                    System.out.println("Logged out successfully! Returning to the main menu.");
                                    break;
                                default:
                                    System.out.println("Invalid choice. Please try again.");
                            }

                            if (!userAuth.isLogIn()) 
                            {
                                break; // Exit inner loop if user logs out
                            }
                        }
                    }
                    break;
                case 3:
                    System.out.println("Exiting...");
                    input.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
