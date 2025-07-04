package tryrun;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.io.*;

//method displayCategoryMenu, save, load, addExpenses, deleteExpenses, showExpenses

public class Expenses extends Category
{
	private String category;
	private double amount;
	private String date;
	
	//Constructor
	public Expenses(double amount,  String category, String date)
	{
		this.amount = amount;
		this.category = category;
		this.date = date;
	}
	
	public double getAmount()
	{
		return amount;
	}
	
	public void setAmount(double amount)
	{
		this.amount = amount;
	}
	
	public String getCategory()
	{
		return category;
	}
	
	public void setCategory(String category)
	{
		this.category = category;
	}
	
	public String getDate()
	{
		return date;
	}
	
	public void setDate(String date)
	{
		this.date = date;
	}
	
	@Override
    public String toString()
    {
        return "Date: " + date + " | Amount: RM " + amount + " | Category: " + category;
    }
	
	//Store all the expenses object in a list
	public static void addExpenses(ArrayList<Expenses> expensesList)
	{
		Scanner input = new Scanner(System.in);
		String date = null;
		//Validate date format
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		boolean validDate = false;
		
		while (!validDate)
		{
			System.out.println("Enter date (dd/mm/yyyy): ");
			date = input.nextLine();
			
			try
			{
				LocalDate.parse(date, formatter);
				validDate = true;
			}
			catch (DateTimeParseException e)
			{
				System.out.println("Invalid date format. Please enter the date in dd/mm/yyyy format.");
			}
		}
	
		Expenses expense = new Expenses(0, null, null);
		String response = "yes";

		//Loop to ask user whether they want to continue add expenses to the list
		do 
		{
			int choice = 0;
			boolean validInput = false;
			
			while (!validInput)
			{
				try
				{
					expense.displayCategoryMenu();
					System.out.println("Enter the number of expenses category: ");
					choice = input.nextInt();
					
					//Exception handling to make sure user choose valid category
					if (choice < 1 || choice > 5)
						System.out.println("Invalid input. Please select a valid category.");
					else
						validInput = true;
				}
				catch (InputMismatchException e)
				{
					System.out.println("Invalid input. Please enter a number.");
					input.next();
				}
			}
			
			String category;
			switch (choice) 
			{
	        	case 1: 
	        		category = "FOOD"; 
	        		break;
	        	case 2: 
	        		category = "GROCERIES"; 
	        		break;
	        	case 3: 
	        		category = "TRANSPORTATION"; 
	        		break;
	        	case 4: 
	        		category = "LEISURE"; 
	        		break;
	        	case 5: 
	        		category = "HEALTH"; 
	        		break;
	        	default: 
	        		category = "UNKNOWN"; 
	        		break;
			}
	            
			double amount = 0;
			boolean validAmount = false;
			
			while(!validAmount)
			{
				try
				{
					System.out.println("Enter the amount for " + category + ": RM ");
					amount = input.nextDouble();
					
					//Exception handling to prevent negative input
					if (amount <0)
						System.out.println("Amount cannot be negative. Please enter a vaid amount.");
					else
						validAmount = true;
				}
				catch (InputMismatchException e)
				{
					System.out.println("Invalid input. Please enter a numeric value.");
					input.next();
				}
			}
			
			//Add user's input to expenses list
			Expenses expenses = new Expenses (amount, category, date);
			expensesList.add(expenses);
			
			System.out.println("Do you want to enter new expenses? (yes/no): ");
			//To avoid incorrect capitalization
			response = input.next().toLowerCase();
				
		} while (response.equals("yes"));
		//Show current expenses list after user do not want to continue entering a new one
	       Expenses.showExpenses(expensesList);
	}
	
	//save expenses list to ExpensesList.txt file
	public static void save(ArrayList<Expenses> expensesList) 
	{
	    try (PrintWriter outputFile = new PrintWriter(new FileWriter("ExpensesList.txt"))) 
	    {
	        for (Expenses ex : expensesList) 
	        {
	            outputFile.printf("Date: %s  Amount: RM%.2f  Category: %s%n", ex.getDate(), ex.getAmount(), ex.getCategory());
	        }
	        System.out.println("Expenses have been saved to the file.");
	    } 
	    catch (IOException e) 
	    {
	        System.out.println("Failed to save expenses list: " + e.getMessage());
	    }
	}
	
	//load expenses list from ExpensesList.txt file
	public static void load(ArrayList<Expenses> expensesList) 
	{
	    File file = new File("ExpensesList.txt");
	    if (!file.exists()) 
	    {
	        try 
	        {
	            file.createNewFile();
	            System.out.println("ExpensesList.txt file created.");
	        } 
	        catch (IOException e) 
	        {
	            System.out.println("Failed to create ExpensesList.txt: " + e.getMessage());
	        }
	    } 

	    try (Scanner inputFile = new Scanner(file)) 
	    {
	        while (inputFile.hasNextLine()) 
	        {
	            String line = inputFile.nextLine();
	            String[] parts = line.split("  "); // Using comma as delimiter
	            if (parts.length == 3) 
	            {
	                String date = parts[0].replace("Date: ", "").trim();
	                double amount = Double.parseDouble(parts[1].replace("Amount: RM", "").trim());
	                String category = parts[2].replace("Category: ", "").trim();

	                Expenses ex = new Expenses(amount, category, date);
	                expensesList.add(ex);
	            }
	        }
	    } 
	    catch (FileNotFoundException e) 
	    {
	        System.out.println("Failed to load expenses list: " + e.getMessage());
	    }
	}
	
	public static void deleteExpenses(ArrayList<Expenses> expensesList)
    {
        Scanner input = new Scanner(System.in);
        //Show current expenses list and ask user for the index of the expense to delete
        Expenses.showExpenses(expensesList);
        System.out.println("Enter the number of the expense to delete: ");
        int indexToDelete = input.nextInt() - 1; 

        if (indexToDelete >= 0 && indexToDelete < expensesList.size())
        {
            expensesList.remove(indexToDelete);
            System.out.println("Expense removed successfully.");
        }
        else
        {
            System.out.println("Invalid index. No expense removed.");
        }
        
        // Save changes to file
        save(expensesList);
    }
	
    // Display existing expenses
	public static void showExpenses(ArrayList<Expenses> expensesList)
    {
        System.out.println("\nCurrent Expenses: ");
	    System.out.printf("%-15s %15s %20s%n", "Record Date", "Amount(RM)", "Expenses Type");
	    for (Expenses ex : expensesList)
	    {
	        System.out.printf("%-15s %15.2f %20s%n", ex.getDate(), ex.getAmount(), ex.getCategory());
	    }
    }

	@Override
	public void displayCategoryMenu()
	{
		System.out.println("===============================CATEGORY===============================");
		System.out.println("1： FOOD\n2: GROCERIES\n3: TRANSPORTATION\n4: LEISURE\n5: HEALTH\n ");
	}
}
