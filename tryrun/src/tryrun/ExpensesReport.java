package tryrun;

import java.util.*;

/*
 * 	This class calculates and provides statistics for expenses
 */

public class ExpensesReport {
	private double overallExpenses;
	private double averageOverallExpenses;
	private double monthlyExpenses;
	private double monthlyExpensesByCategory;
	
	private ArrayList<String[]> loadExpensesData() {
	    ArrayList<String[]> ExpensesData = new ArrayList<>();
	    FinancialReportReadFile.loadFile("ExpensesList", ExpensesData);
	    return ExpensesData;
	}

	//Getter methods
	public double getMonthlyExpenses() {
		return monthlyExpenses;
	}
	
	public double getMonthlyExpensesByCategory() {
		return monthlyExpensesByCategory;
	}
	
	private static final String[] MONTHDESC = {"", "January", "February", "March", 
            "April", "May", "June", "July", 
            "August", "September", "October", 
            "November", "December"};

	
	//Calculates and displays the overall expenses
	public void CalculateOverallExpenses() {
		ArrayList<String[]> ExpensesData = loadExpensesData();
		double sumExpenses = 0.0;
		
		for (String[] data : ExpensesData) {
		    double expenses = Double.parseDouble(data[1]);
		    sumExpenses += expenses;
		}
		    
		overallExpenses = sumExpenses;
		averageOverallExpenses = sumExpenses/ExpensesData.size();
		

		System.out.printf("Overall Expenses : RM %.2f\n", overallExpenses);
		System.out.printf("Average spend per expenses : RM %.2f\n\n", averageOverallExpenses);
		
		
		
	
		
	}
	
	
	//Calculates and displays expenses by a specific category
	public void CalculateByCategoryExpenses(String category) {
		ArrayList<String[]> ExpensesData = loadExpensesData();

		double sumCategory = 0.0;
		int categoryCount = 0;
		
		
		
		for(String[] data: ExpensesData) {
			if(data[2].equals(category)) {
				double amount = Double.parseDouble(data[1]);
	        	sumCategory += amount;
	        	categoryCount++;
	        	}	
			}
		
		System.out.println("[" + category +"]");
		System.out.printf("Overall Expenses : RM %.2f\n",sumCategory);
		System.out.printf("Average Overall Expenses : RM %.2f\n\n", sumCategory/categoryCount);
	}
	
	
	//Calculates and displays the expenses of a specific month
	public void CalculateMonthlyExpenses(int month, int year) {
		ArrayList<String[]> ExpensesData = loadExpensesData();

		double sumExpenses = 0.0;
		int daysInMonth;
		
		if (month ==2) {
			if(isLeapYear(year)) {
				daysInMonth =29;
			} else {
				daysInMonth =28;
				}
		}else if (month ==4 || month==6
				|| month ==9 || month==11) {
			daysInMonth =30;
		} else {
			daysInMonth =31;
		}

		
		for(String[] data: ExpensesData) {
			String [] dateParts = data[0].split("/");
			int dataMonth = Integer.parseInt(dateParts[1]);
			int dataYear = Integer.parseInt(dateParts[2]);
			
			if(dataYear == year && dataMonth == month) {
				double amount = Double.parseDouble(data[1]);
	        	sumExpenses += amount;
	        	}
			
	        }
		
		monthlyExpenses = sumExpenses;
		System.out.printf("Total Expenses on %s (%d): RM %.2f\n", MONTHDESC[month],year,sumExpenses);
		System.out.printf("Average daily expenses on %s (%d): RM %.2f\n\n",MONTHDESC[month],year,sumExpenses/daysInMonth);
		
	}
	
	//Calculates and displays the expenses of a specific month by a specific category
	public void CalculateMonthlyExpensesByCategory(String category,int month, int year, boolean isPrint) {
		ArrayList<String[]> ExpensesData = loadExpensesData();

		double sumCategory = 0.0;
		int daysInMonth;
		
		if (month ==2) {
			if(isLeapYear(year)) {
				daysInMonth =29;
			} else {
				daysInMonth =28;
				}
		}else if (month ==4 || month==6
				|| month ==9 || month==11) {
			daysInMonth =30;
		} else {
			daysInMonth =31;
		}

		
		for(String[] data: ExpensesData) {
			String [] dateParts = data[0].split("/");
			int dataMonth = Integer.parseInt(dateParts[1]);
			int dataYear = Integer.parseInt(dateParts[2]);
			
			if(data[2].equals(category) &&dataYear == year && dataMonth == month) {
				double amount = Double.parseDouble(data[1]);
	        	sumCategory += amount;

	        	}
			
	        }
		
		monthlyExpensesByCategory = sumCategory;
		
		if (isPrint) {
		System.out.println("[" + category +"]");
		System.out.printf("Total Expenses on %s (%d): RM %.2f\n", MONTHDESC[month],year,sumCategory);
		System.out.printf("Average daily expenses on %s (%d): RM %.2f\n",MONTHDESC[month],year,sumCategory/daysInMonth);
		}
		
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


