package tryrun;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter; 
import java.time.format.DateTimeParseException;

public class ReminderMenu 
{
    private final ReminderManager reminderManager;
    private final Scanner input;

    public ReminderMenu(ReminderManager reminderManager, Scanner input) 
    {
        this.reminderManager = reminderManager;
        this.input = input;
    }

    public void showMenu() 
    {
        while (true) 
        {
            System.out.println("Reminder Menu");
            System.out.println("1. Add Reminder");
            System.out.println("2. Show Reminders");
            System.out.println("3. Update Reminder");
            System.out.println("4. Return to Main Menu");
            System.out.print("Choose an option: ");
            int option = input.nextInt();
            input.nextLine(); // Consume the newline character

            switch (option) {
                case 1:
                    addReminder();
                    break;
                case 2:
                    reminderManager.showReminders();
                    break;
                case 3:
                    updateReminder();
                    break;
                case 4:
                    return; // Exit reminder menu
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void addReminder() 
    {
        System.out.print("Enter Reminder ID: ");
        String id = input.nextLine();

        System.out.print("Enter Reminder Type: ");
        String type = input.nextLine();

        System.out.print("Enter Reminder Text: ");
        String text = input.nextLine();
        
        //Manual validation for date input in "dd-mm-yyyy" format 
        LocalDate date = null;
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
        while (date == null)
        {
        	System.out.print("Enter Date (dd-MM-yyyy): ");
        	String date1 = input.nextLine();
        	
        	if (isValidDate(date1))
        	{
        		try
        		{
        			date = LocalDate.parse(date1, format);
        		} catch (DateTimeParseException e)
        		{
        			System.out.println("Invalid date. Please try again.");
        		}
        	} else
        	{
        		System.out.println("Invalid date format. Please use dd-MM-yyyy.");
        	}
        	
        }
        
        System.out.print("Enter Amount: RM");
        double amount = input.nextDouble();
        input.nextLine(); //consume new line
        
        //Create Reminder with all fields
        Reminder reminder = new Reminder(id, type, text, date, amount);
        reminderManager.addReminder(reminder);
        System.out.println("Reminder added successfully.");
    }

    // Method to manually validate date format
    private boolean isValidDate(String date1) 
    {
		// Basic format validation: Length check and splitting by '-'
		if (date1.length() != 10 || date1.charAt(2) != '-' || date1.charAt(5) != '-')
		{
			return false;
		}
		
		String[] parts = date1.split("-");
		if (parts.length != 3)
			return false;
		
		try
		{
			int day = Integer.parseInt(parts[0]);
			int month = Integer.parseInt(parts[1]);
			int year = Integer.parseInt(parts[2]);
			
			//Basic range checks for day, month, year
			if (day < 1 || day > 31 || month < 1 || month > 12 || year < 1000 || year > 9999)
			{
				return false;
			}
			
			//Additional checks for specific months and leap years can be added here
			return true;
		}catch (NumberFormatException e)
		{
			// if any part of the date is not a number, it's invalid
			return false;
		}
	}

	private void updateReminder() 
    {
        System.out.print("Enter Reminder ID to update: ");
        String id = input.nextLine();

        Reminder reminder = reminderManager.getReminder(id);
        if (reminder != null) 
        {
            System.out.print("Enter new Reminder Text: ");
            String newText = input.nextLine();
            reminder.setReminderText(newText);

            reminderManager.updateReminder(reminder);
            System.out.println("Reminder updated successfully.");
        } else 
        {
            System.out.println("Reminder not found.");
        }
    }
}
