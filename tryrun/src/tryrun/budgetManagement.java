package tryrun;

public class budgetManagement 
{
	private String type;
	private double amount;
	private String date;
	
	//predefined expenses types
	private static final String[] TYPES = {"FOOD", "GROCERIES", "HEALTH", "LEISURE", "TRANSPORTATION"};
	
	public String getType()
	{
		return type;
	}
	
	public void setType(String type)
	{
		this.type = type;
	}
    
	public static String[] getTypeList()
	{
		return TYPES;
	}
	
	public double getAmount()
	{
		return amount;
	}
	
	public void setAmount(double amount)
	{
		this.amount = amount;
	}
	
	public String getDate()
	{
		return date;
	}
	
	public void setDate(String date)
	{
		this.date = date;
	}
	
	//constructor 
	public budgetManagement(String date, double amount, String type)
	{
        this.date = date;
        this.amount = amount;
        this.type = type;
	}
}

