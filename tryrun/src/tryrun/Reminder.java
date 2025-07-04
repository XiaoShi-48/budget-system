package tryrun;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.format.DateTimeFormatter;

public class Reminder 
{
    private String reminderId;
    private String type;
    private String reminderText;
    private boolean isCompleted;
    private LocalDate date;
    private double amount;

    public Reminder(String reminderId, String type, String reminderText, LocalDate date, double amount) 
    {
        this.reminderId = reminderId;
        this.type = type;
        this.reminderText = reminderText;
        this.isCompleted = false;
        this.date = date;
        this.amount = amount;
    }
    
    public String getReminderId() 
    {
        return reminderId;
    }

    public String getType() 
    {
        return type;
    }

    public String getReminderText() 
    {
        return reminderText;
    }

    public void setReminderText(String reminderText) 
    {
        this.reminderText = reminderText;
    }

    public boolean checkReminderStatus() 
    {
        return isCompleted;
    }

    public void markAsCompleted() 
    {
        this.isCompleted = true;
    }

    public LocalDate getDate()
    {
    	return date;
    }
    
    public void setDate(LocalDate date)
    {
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
    
    @Override
    public String toString() 
    {
        return reminderId + "|" + type + "|" + reminderText + "|" + isCompleted + "|" + date + "|" + amount;
    }

    public static Reminder fromString(String reminderString) 
    {
        String[] parts = reminderString.split("\\|");
        
        // Check if the number of parts is correct
        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid reminder string format: " + reminderString);
        }
        
        LocalDate date;
        double amount;
        
        try {
            // Parse the date and amount
            date = LocalDate.parse(parts[4].trim());
            amount = Double.parseDouble(parts[5].trim());
        } catch (DateTimeParseException | NumberFormatException e) 
        {
            throw new IllegalArgumentException("Invalid date or amount format in string: " + reminderString, e);
        }
        
        // Create the reminder object
        Reminder reminder = new Reminder(parts[0].trim(), parts[1].trim(), parts[2].trim(), date, amount);
        
        // Mark as completed if necessary
        if (parts[3].trim().equalsIgnoreCase("true")) {
            reminder.markAsCompleted();
        }
        
        return reminder;
    }
}
