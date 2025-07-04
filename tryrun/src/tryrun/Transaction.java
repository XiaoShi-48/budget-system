package tryrun;

import java.util.*;
import java.io.FileNotFoundException;


public class Transaction 
{	
	private ArrayList<Expenses> expensesList;
    private ArrayList<Income> incomeList;
    private Scanner input;

    public Transaction(ArrayList<Expenses> expensesList, ArrayList<Income> incomeList, Scanner input) 
    {
        this.expensesList = expensesList;
        this.incomeList = incomeList;
        this.input = input;
    }
    
    public void showMenu()
    {
    	int choice;
    	do
        {
            displayMenu();
            choice = input.nextInt();

            switch (choice)
            {
                case 1:
                    Expenses.addExpenses(expensesList);
                    Expenses.save(expensesList);
                    break;

                case 2:
                    Expenses.deleteExpenses(expensesList);
                    Expenses.save(expensesList);
                    break;

                case 3:
                    Income.addIncome(incomeList);
                    Income.save(incomeList);
                    break;

                case 4:
                    Income.deleteIncome(incomeList);
                    Income.save(incomeList);
                    break;

                case 5:
                    System.out.println("Returning to main menu...");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);
    }
	
	private static void displayMenu()
	{
		System.out.println("\n===============================MENU===============================");
		System.out.println("1： Add expenses\n2: Delete Expenses\n3: Add income\n4: Delete Income\n5: Exit\n ");
		System.out.println("Enter your choice: ");
	}
}

