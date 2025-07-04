package tryrun;

import java.util.ArrayList;

/*
 * 	This class calculates and provides statistics for income
 */

public class IncomeReport {
	private double overallIncome;
	private double averageOverallIncome;
	private double monthIncome;
	
	//Getter methods
	public double getMonthlyIncome() {
		return monthIncome;
	}
	
	//Calculates and displays the overall income
	public void CalculateOverallIncome() {
		ArrayList<String[]> IncomeData = new ArrayList<String[]>();
		FinancialReportReadFile.loadFile("IncomeList",IncomeData);
		
		double sumIncome = 0.0;
		
		for (String[] data : IncomeData) {
		    double expenses = Double.parseDouble(data[1]);
		    sumIncome += expenses;
		}
		    
		overallIncome = sumIncome;
		averageOverallIncome = sumIncome/IncomeData.size();
		

		System.out.printf("Overall Income : RM %.2f\n", overallIncome);
		System.out.printf("Average Overall Income : RM %.2f\n\n", averageOverallIncome);
		
		
		
	
		
	}
	
	//Calculates and displays income by a specific category
	public void CalculateByCategoryIncome(String category) {
		ArrayList<String[]> IncomeData = new ArrayList<String[]>();
		FinancialReportReadFile.loadFile("IncomeList",IncomeData);
		
		double sumCategory = 0.0;
		int categoryCount = 0;
		
		
		
		for(String[] data: IncomeData) {
			if(data[2].equals(category)) {
				double amount = Double.parseDouble(data[1]);
	        	sumCategory += amount;
	        	categoryCount++;
	        	}	
			}
		
		System.out.println("[" + category +"]");
		System.out.printf("Overall Income : RM %.2f\n",sumCategory);
		System.out.printf("Average Overall Income : RM %.2f\n\n", sumCategory/categoryCount);
	}
	
	//Calculates and displays the income of a specific month
	public void CalculateMonthlyIncome(int month, int year) {
		ArrayList<String[]> IncomeData = new ArrayList<String[]>();
		FinancialReportReadFile.loadFile("IncomeList",IncomeData);
		
		double sumIncome = 0.0;
	
		for(String[] data: IncomeData) {
			String [] dateParts = data[0].split("/");
			int dataMonth = Integer.parseInt(dateParts[1]);
			int dataYear = Integer.parseInt(dateParts[2]);
			
			if(dataYear == year && dataMonth == month) {
				double amount = Double.parseDouble(data[1]);
	        	sumIncome += amount;
	        	}
			
	        }
		
		String [] monthDesc = {"","January", "February", "March",
				"April", "May","June", "July", "August", 
				"September", "October", "November", "December"};
		
		monthIncome = sumIncome;
		System.out.printf("Total Income on %s (%d): RM %.2f\n", monthDesc[month],year,sumIncome);
		
	}
	
	//Calculates and displays the income of a specific month by a specific category
	public void CalculateMonthlyIncomeByCategory(String category,int month, int year) {
		ArrayList<String[]> IncomeData = new ArrayList<String[]>();
		FinancialReportReadFile.loadFile("IncomeList",IncomeData);
		
		double sumCategory = 0.0;
		
		for(String[] data: IncomeData) {
			String [] dateParts = data[0].split("/");
			int dataMonth = Integer.parseInt(dateParts[1]);
			int dataYear = Integer.parseInt(dateParts[2]);
			
			if(data[2].equals(category) &&dataYear == year && dataMonth == month) {
				double amount = Double.parseDouble(data[1]);
	        	sumCategory += amount;

	        	}
			
	        }
		
		String [] monthDesc = {"","January", "February", "March",
				"April", "May","June", "July", "August", 
				"September", "October", "November", "December"};
		
		
		System.out.println("[" + category +"]");
		System.out.printf("Total Income on %s (%d): RM %.2f\n", monthDesc[month],year,sumCategory);
	
		
	}
	
	//To determine whether the year is a leap year
	public static boolean isLeapYear(int year){
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0) {
            return true;
        } else {
            return false;
        }
    }
	
}
