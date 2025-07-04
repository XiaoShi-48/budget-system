package tryrun;

/*
 * This class evaluates and reports the performance of the budget for a specific category 
 */

public class BudgetPerformance {
	private String budgetPerformanceStatus;
	
	private static final String[] MONTHDESC = {"", "January", "February", "March", 
            "April", "May", "June", "July", 
            "August", "September", "October", 
            "November", "December"};
	
	public String getBudgetPerformanceStatus(){
		return budgetPerformanceStatus;
	}
	
	//Calculates and displays the budget performance for a specific category in a given month and year
	public void CalculateMonthBudgetPerformance(int month, int year, String category) {
		ExpensesReport er = new ExpensesReport();
		er.CalculateMonthlyExpensesByCategory(category,month, year,false);
		double monthExpenses = er.getMonthlyExpensesByCategory();
		
		System.out.println();
		BudgetReport br = new BudgetReport();
		br.CalculateMonthlyBudget(month, year,category);
		double monthBudget = br.getCategoryBudget();
		
		boolean isOver = isOverBudget(monthBudget,monthExpenses);
		
		

		if (isOver) {
			System.out.printf("%s Expenses : RM %.2f\n", category,monthExpenses);
			System.out.println("");
			System.out.printf("You are OUT OF BUDGET for %s on %s (%d)\n",category,MONTHDESC[month],year);
			if ((monthBudget - monthExpenses)==0)
				System.out.println("Remaining amount: RM 0.00");
			else
				System.out.printf("Overspent amount : RM %.2f\n",(monthBudget - monthExpenses)*-1);
			budgetPerformanceStatus = "OUT OF BUDGET";
		} else {
			System.out.printf("%s Expenses : RM %.2f\n", category,monthExpenses);
			System.out.println("");
			System.out.printf("You are WITHIN BUDGET for %s on %s (%d)\n", category, MONTHDESC[month], year);
			System.out.printf("Remaining amount: RM %.2f\n", (monthBudget - monthExpenses));
			budgetPerformanceStatus = "WITHIN BUDGET";
		}
		
	}
	
	//Determines if the budget is exceeded based on the provided budget and expenses
	public boolean isOverBudget(double monthBudget, double monthExpenses) {
		return monthBudget <= monthExpenses;
		
	}
}
