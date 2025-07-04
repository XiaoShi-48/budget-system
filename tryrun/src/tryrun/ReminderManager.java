package tryrun;

import java.io.*;
import java.util.*;

public class ReminderManager 
{
    private static final String REMINDER_FILE = "reminders.txt";

    public void addReminder(Reminder reminder) 
    {
        try (FileWriter fileWriter = new FileWriter(REMINDER_FILE, true);
             PrintWriter printWriter = new PrintWriter(fileWriter)) 
        {
            printWriter.println(reminder.toString());
        } catch (IOException e) 
        {
            System.err.println("Error writing reminder: " + e.getMessage());
        }
    }

    public void showReminders() 
    {
        try (Scanner input = new Scanner(new File(REMINDER_FILE))) 
        {
            while (input.hasNextLine()) 
            {
                String line = input.nextLine();
                Reminder reminder = Reminder.fromString(line);
                System.out.println("ID: " + reminder.getReminderId()
                    + ", Type: " + reminder.getType()
                    + ", Text: " + reminder.getReminderText()
                    + ", Date: " + reminder.getDate()
                    + ", Amount: RM" + reminder.getAmount()
                    + ", Completed: " + reminder.checkReminderStatus());
            }
        } catch (IOException e) 
        {
            System.err.println("Error reading reminders: " + e.getMessage());
        }
    }

    public Reminder getReminder(String reminderId) 
    {
        try (Scanner scanner = new Scanner(new File(REMINDER_FILE))) 
        {
            while (scanner.hasNextLine()) 
            {
                String line = scanner.nextLine();
                Reminder reminder = Reminder.fromString(line);
                if (reminder.getReminderId().equals(reminderId)) 
                {
                    return reminder;
                }
            }
        } catch (IOException e) 
        {
            System.err.println("Error reading reminders: " + e.getMessage());
        }
        return null;
    }

    public void updateReminder(Reminder updatedReminder) 
    {
        List<Reminder> reminders = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(REMINDER_FILE))) 
        {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                Reminder reminder = Reminder.fromString(line);
                if (reminder.getReminderId().equals(updatedReminder.getReminderId())) 
                {
                    reminders.add(updatedReminder);
                } else 
                {
                    reminders.add(reminder);
                }
            }
        } catch (IOException e) 
        {
            System.err.println("Error reading reminders: " + e.getMessage());
        }

        try (FileWriter fileWriter = new FileWriter(REMINDER_FILE);
             PrintWriter printWriter = new PrintWriter(fileWriter)) 
        {
            for (Reminder reminder : reminders) 
            {
                printWriter.println(reminder.toString());
            }
        } catch (IOException e) 
        {
            System.err.println("Error writing reminders: " + e.getMessage());
        }
    }
}
