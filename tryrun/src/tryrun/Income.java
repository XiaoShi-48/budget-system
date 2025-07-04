package tryrun;

import java.io.*;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

//method displayCategoryMenu, save, load, addIncome, deleteIncome, showIncome


public class Income extends Category
{
	private String category;
	private double income;
	private String date;
	
	//Constructor
	public Income(double income, String category, String date)
	{
		this.income = income;
		this.category = category;
		this.date = date;
	}
	
	public double getIncome()
	{
		return income;
	}
	
	public void setIncome(double income)
	{
		this.income = income;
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
        return "Date: " + date + " | Amount: RM " + income + " | Category: " + category;
    }
	
	//Store all the income object in a list
	public static void addIncome(ArrayList<Income> incomeList)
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
				LocalDate.parse(date,formatter);
				validDate = true;
			}
			catch (DateTimeParseException e)
			{
				System.out.println("Invalid date format. Please enter the date in dd/mm/yyyy format.");
			}

		}
		Income income = new Income(0, null, null);
		income.displayCategoryMenu();
		String response = "yes";
		
		//Loop to ask user whether they want to continue add income to the list
		do 
		{
			int choice = 0;
			boolean validInput = false;
			
			while (!validInput)
			{
				try
				{
					System.out.println("Enter the number of income category: ");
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
	        		category = "RENTAL"; 
	        		break;
	        	case 2: 
	        		category = "INTEREST"; 
	        		break;
	        	case 3: 
	        		category = "DIVIDEND"; 
	        		break;
	        	case 4: 
	        		category = "COMMISSION"; 
	        		break;
	        	case 5: 
	        		category = "SALARY"; 
	        		break;
	        	default: 
	        		category = "UNKNOWN"; 
	        		break;
			}
			
			double amount = 0;
			boolean validIncome = false;
			
			while(!validIncome)
			{
				try
				{
					System.out.println("Enter the amount for " + category + ": RM ");
					amount = input.nextDouble();	
					
					//Exception handling to prevent negative input
					if(amount < 0)
						System.out.println("Amount cannot be negative. Please enter a valid amount.");
					else
						validIncome = true;
				}
				catch (InputMismatchException e)
				{
					System.out.println("Invalid input. Please enter a numeric value.");
					input.next();
				}
			}
			
			//Add user's input to income list
			Income newIncome = new Income (amount, category, date);
			incomeList.add(newIncome);
				
			System.out.println("Do you want to add new income? (yes/no): ");
			//To avoid incorrect capitalization
			response = input.next().toLowerCase();
			
		} while (response.equals("yes"));
		//Show current income list after user do not want to continue entering a new one
        Income.showIncome(incomeList);
	}	
	
	//save income list to IncomeList.txt file
	public static void save(ArrayList<Income> incomeList) 
	{
	    try (PrintWriter outputFile = new PrintWriter(new FileWriter("IncomeList.txt"))) 
	    {
	        for (Income in : incomeList) 
	        {
	            outputFile.printf("Date: %s  Amount: RM%.2f  Category: %s%n", in.getDate(), in.getIncome(), in.getCategory());
	        }
	        System.out.println("Income has been saved to the file.");
	    } 
	    catch (IOException e) 
	    {
	        System.out.println("Failed to save income list: " + e.getMessage());
	    }
	}
	
	//load income list from IncomeList.txt file
	public static void load(ArrayList<Income> incomeList) 
	{
	    File file = new File("IncomeList.txt");
	    if (!file.exists()) 
	    {
	        try 
	        {
	            file.createNewFile();
	            System.out.println("IncomeList.txt file created.");
	        } 
	        catch (IOException e) 
	        {
	            System.out.println("Failed to create IncomeList.txt: " + e.getMessage());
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

	                Income in = new Income(amount, category, date);
	                incomeList.add(in);
	            }
	        }
	    } 
	    catch (FileNotFoundException e) 
	    {
	        System.out.println("Failed to load income list: " + e.getMessage());
	    }
	}
	
	public static void deleteIncome(ArrayList<Income> incomeList)
    {
        Scanner input = new Scanner(System.in);
        //Show current expenses list and ask user for the index of the expense to delete
        Income.showIncome(incomeList);
        System.out.println("Enter the number of the income to delete: ");
        int indexToDelete = input.nextInt() - 1; 

        if (indexToDelete >= 0 && indexToDelete < incomeList.size())
        {
            incomeList.remove(indexToDelete);
            System.out.println("Income removed successfully.");
        }
        else
        {
            System.out.println("Invalid index. No income removed.");
        }
        
        // Save changes to file
        save(incomeList);
    }
	
	public static void showIncome(ArrayList<Income> incomeList)
    {
        // Display existing income
		 System.out.println("\nCurrent Expenses: ");
		 System.out.printf("%-15s %15s %20s%n", "Record Date", "Amount(RM)", "Income Type");
		 System.out.println("Current income:");
		 for (Income in : incomeList)
		    {
		        System.out.printf("%-15s %15.2f %20s%n", in.getDate(), in.getIncome(), in.getCategory());
		    }
    }

	@Override
	public void displayCategoryMenu()
	{
		System.out.println("===============================CATEGORY===============================");
		System.out.println("1： RENTAL\n2: INTEREST\n3: DIVIDEND\n4： COMMISSION\n5: SALARY\n");
	}
}
