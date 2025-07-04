package tryrun;

import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

//method displayType, save, load, addBgt, updateBgt, deleteBdg, printBdgList

public class budgetManager
{	
	//list to store all budget objects
	private static ArrayList<budgetManagement> budgetList = new ArrayList<>();
	
	//display available budget types
	public static void displayType()
	{
		System.out.println("--------------------------------------------------------");
		System.out.println("| " + String.join(" | ", budgetManagement.getTypeList()) + " |");
		System.out.println("--------------------------------------------------------");
	}
	
	//save budget list to BudgetList.txt file
	public static void save() 
	{
	    try (FileWriter fw = new FileWriter("BudgetList.txt");
	         PrintWriter outputFile = new PrintWriter(fw)) 
	    {
	        for (budgetManagement bm : budgetList) 
	        {
	            outputFile.println(bm.getDate() + " " + bm.getAmount() + " " + bm.getType());
	        }
	    } 
	    catch (IOException e) 
	    {
	        System.out.println("Failed to save budget list: " + e.getMessage());
	    }
	}
	
	//load budget list from BudgetList.txt file
	public static void load(ArrayList<budgetManagement> budgetList) 
	{
	    File file = new File("BudgetList.txt");
	    if (!file.exists()) 
	    {
	        try 
	        {
	            file.createNewFile();
	            System.out.println("BudgetList.txt file created.");
	        } 
	        catch (IOException e) 
	        {
	            System.out.println("Failed to create BudgetList.txt: " + e.getMessage());
	        }
	    } 

	    try (Scanner inputFile = new Scanner(file)) 
	    {
	        while (inputFile.hasNextLine()) 
	        {
	        	String line = inputFile.nextLine();
                String[] parts = line.split(" ");
                if (parts.length == 3) 
                {
                	String date = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    String type = parts[2];
                    
                    budgetManagement bm = new budgetManagement(date, amount, type);
                    budgetList.add(bm);
	            }
	        }
	    } 
	    catch (FileNotFoundException e) 
	    {
	        System.out.println("Failed to load expenses list: " + e.getMessage());
	    }
	}


	//add new budget to list
	public static void addBgt() throws IOException 
    {
        load(budgetList); // Load the data from the file to ensure the list is up-to-date
        Scanner input = new Scanner(System.in);
        String ans;
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        do 
        {
            displayType();
            boolean validT;
            boolean exist = false;
            String type;
            
            // Check if the budget type entered is correct, if not, loop
            do 
            {
                System.out.print("Enter budget type: ");
                type = input.nextLine().toUpperCase();
                validT = false;

                for (String validType : budgetManagement.getTypeList()) 
                {
                    if (validType.equals(type)) 
                    {
                        validT = true;
                        break;
                    }
                }

                if (!validT) 
                {
                    System.out.println("Invalid type entered.\nPlease refer to the type list provided above.");
                }
                
            } while (!validT);

            // Check if the budget type already exists
            for (budgetManagement bM : budgetList) 
            {
                if (bM.getType().equals(type)) 
                {
                    exist = true;
                    System.out.println("Budget " + type + " already exists.");
                    System.out.println("Please set budget for another type.");
                    break;
                }
            }
            
            // Only add a new budget if it does not exist
            if (!exist) 
            {
                double amount = 0;
    			boolean validAmount = false;
    			
    			while(!validAmount)
    			{
    				try
    				{
    	                System.out.print("Enter the amount: RM");
    	                amount = input.nextDouble();
    	                input.nextLine();
    					
    					if (amount <0)
    						System.out.println("Amount cannot be negative. Please enter a valid amount.");
    					else
    						validAmount = true;
    				}
    				catch (InputMismatchException e)
    				{
    					System.out.println("Invalid input. Please enter a numeric value.");
    					input.next();
    				}
    			}
                
        		boolean validDate = false;
                String date = "";
                while (!validDate)
        		{
                	System.out.print("Enter the date for record purpose (dd/mm/yyyy): ");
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
                
                budgetManagement newBudget = new budgetManagement(date, amount, type);
                budgetList.add(newBudget);
                System.out.println("New budget has been added.");
                
                printBgtList();
            }
            
            System.out.println("\nDo you still want to set budget for another type? (Y/N): ");
            ans = input.nextLine().toUpperCase();
            
        } while (ans.equals("YES") || ans.equals("Y"));
    }

	//update existing budget in list
    public static void updateBgt() throws FileNotFoundException
    {
        Scanner input = new Scanner(System.in);
        String ans;
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        load(budgetList);

        do
        {
            boolean exist1 = false;
            printBgtList();
            System.out.print("\nEnter the budget type you want to edit: ");
            String editT = input.nextLine().toUpperCase();
            
            for (budgetManagement bM : budgetList) 
            {
                if (bM.getType().equals(editT)) 
                {
                    exist1 = true;
                    
                    double newAmount = 0;
        			boolean validAmount = false;
        			
        			while(!validAmount)
        			{
        				try
        				{
        					System.out.print("Enter new amount: RM");
                            newAmount = input.nextDouble();
                            input.nextLine();
        					
        					if (newAmount <0)
        						System.out.println("Amount cannot be negative. Please enter a valid amount.");
        					else
        						validAmount = true;
        				}
        				catch (InputMismatchException e)
        				{
        					System.out.println("Invalid input. Please enter a numeric value.");
        					input.next();
        				}
        			}
              
                    boolean validDate = false;
                    while (!validDate)
            		{
            			System.out.print("Enter new date: ");
                        String newDate = input.nextLine();
            			
            			try
            			{
            				LocalDate.parse(newDate, formatter);
            				validDate = true;
            				bM.setDate(newDate);
            			}
            			catch (DateTimeParseException e)
            			{
            				System.out.println("Invalid date format. Please enter the date in dd/mm/yyyy format.");
            			}
            		}
                    
                    bM.setAmount(newAmount);
                                   
                    System.out.println("Budget has been updated.");
                    printBgtList();
                    
                    break;  // Once the budget is updated, break out of the loop
                }
            }
            
            if (!exist1) 
            {
                System.out.println("Budget type not found.");
            }
            
            System.out.println("\nDo you want to update another budget? (Y/N): ");
            ans = input.nextLine().toUpperCase();

        } while (ans.equals("YES") || ans.equals("Y"));
    }
	
    //delete existing budget in list
	public static void deleteBgt() throws FileNotFoundException
	{
        Scanner input = new Scanner(System.in);
        String ans;

        load(budgetList);
        
        do
        {
            boolean exist1 = false;
            printBgtList();
            System.out.print("\nEnter the budget type you want to delete: ");
            String deleteT = input.nextLine().toUpperCase();
            
            // Use an Iterator to safely remove items from the list
            Iterator<budgetManagement> iterator = budgetList.iterator();
            while (iterator.hasNext()) 
            {
                budgetManagement bM = iterator.next();
                if (bM.getType().equals(deleteT)) 
                {
                    iterator.remove();  // Correctly remove the item from the list
                    exist1 = true;
                    System.out.println("Budget has been deleted.");
                    printBgtList();
                    break;  // Exit the loop once the budget is deleted
                }
            }
            
            if (!exist1) 
            {
                System.out.println("Budget type not found.");
            }
            
            System.out.println("\nDo you want to delete another budget? (Y/N): ");
            ans = input.nextLine().toUpperCase();

        } while (ans.equals("YES") || ans.equals("Y"));
    }

	//print budget list
	public static void printBgtList()
	{
	    System.out.println("\nCurrent Budgets: ");
	    System.out.printf("%-15s %15s %15s%n", "Record Date", "Amount(RM)", "Budget Type");

	    for (budgetManagement bm : budgetList)
	    {
	        System.out.printf("%-15s %15.2f %8s%n", bm.getDate(), bm.getAmount(), bm.getType());
	    }
	}

	
}


