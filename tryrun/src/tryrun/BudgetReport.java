package tryrun;

import java.util.*;

/*
 *  This class calculates and provides budget statistics for a specific category.
 */

public class BudgetReport {

	private double categoryBudget;

	public double getCategoryBudget() {
		return categoryBudget;
	}
	
	private ArrayList<String[]> loadBudgetData() {
	    ArrayList<String[]> BudgetData = new ArrayList<>();
	    FinancialReportReadFile.loadFile("BudgetList", BudgetData);
	    return BudgetData;
	}
	
	//Calculates and displays the budget for a specific category in a given month and year
	public void CalculateMonthlyBudget(int month, int year, String category) {
		ArrayList<String[]> BudgetData = loadBudgetData();

		for(String[] data: BudgetData) {
			if(data[2].equals(category)) {
				categoryBudget = Double.parseDouble(data[1]);
	        	
	        	}
		}

		System.out.printf("%s Budget : RM %.2f\n", category,categoryBudget);
		

	}
	
}

