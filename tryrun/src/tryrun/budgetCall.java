package tryrun;

import java.io.*;
import java.util.*;

public class budgetCall 
{
    public static void budgetMenu(ArrayList<budgetCall> budgetList2) throws FileNotFoundException 
    {
        Scanner input = new Scanner(System.in);
        int choice = 0;

		ArrayList <budgetManagement> budgetList = new ArrayList<>();
		budgetManager.load(budgetList);
		
        do
        {
            askToCall();
            System.out.print("Please enter your choice: ");
            
            if (input.hasNextInt()) 
            {
                choice = input.nextInt();
                input.nextLine(); // Consume newline
                
                switch (choice) 
                {
                    case 1:
                        try 
                        {
                            budgetManager.addBgt();
                        } 
                        catch (IOException e) 
                        {
                            System.out.println("Error occurred: " + e.getMessage());
                        }
                        break;
                    
                    case 2:
                        budgetManager.updateBgt();
                        break;
                    
                    case 3:
                        budgetManager.deleteBgt();
                        break;
                    
                    case 4:
                    	 budgetManager.save();
                         System.out.println("Returning to Main Menu...");
                         return; // Exit the method (and thus, the program)
                    
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } 
        } while (choice != 4); // Loop continues until choice is 4

        System.out.println("Exiting Budget Management.");
        input.close();
    }

    public static void askToCall()
    {
        System.out.println("======Budget Management======");
        System.out.println("1. Add Budget Management");
        System.out.println("2. Update Budget Management");
        System.out.println("3. Delete Budget Management");
        System.out.println("4. Main Menu");
    }
}
