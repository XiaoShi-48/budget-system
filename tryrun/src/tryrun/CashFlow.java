package tryrun;

/*
 *  This class calculates and displays cash flow statistics
 */
public class CashFlow {
	private double cashFlow;
	private String cashFlowStatus;
	
	
	//Getter methods
	public double getCashFlow(){
		return cashFlow;
	}
	
	public String getCashFlowStatus(){
		return cashFlowStatus;
	}
	
	private static final String[] MONTHDESC = {"", "January", "February", "March", 
            "April", "May", "June", "July", 
            "August", "September", "October", 
            "November", "December"};
	
	//Calculates and displays the cash flow for a specific month and year
	public void CalculateMonthCashFlow(int month, int year) {
		IncomeReport ir = new IncomeReport();
		ir.CalculateMonthlyIncome(month, year);
		double monthIncome = ir.getMonthlyIncome();
		
		System.out.println();
		ExpensesReport er = new ExpensesReport();
		er.CalculateMonthlyExpenses(month, year);
		double monthExpenses = er.getMonthlyExpenses();
		
	
		cashFlow = monthIncome - monthExpenses;
		
		

		if (cashFlow < 0) {
			cashFlowStatus = "negative";
			cashFlow *=-1;
			System.out.println("Cash Flow Status : " + cashFlowStatus);
			System.out.printf("Overspent amount on %s (%d) : RM %.2f\n",MONTHDESC[month],year,cashFlow);
		} else {
			cashFlowStatus = "postive";
			System.out.println("Cash Flow Status : " + cashFlowStatus);
			System.out.printf("Remaining amount on %s (%d) : RM %.2f\n",MONTHDESC[month],year,cashFlow);
		}
		
	}
	

}

