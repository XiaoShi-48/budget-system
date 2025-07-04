package tryrun;

import java.util.*;

/*
 *	This class is the main interface for generating financial reports 
 */

public class FinancialReport {
	private static final String[] MONTHDESC = {"", "JANUARY", "FEBRUARY", "MARCH", 
            "APRIL", "MAY", "JUNE", "JULY", 
            "AUGUST", "SEPTEMBER", "OCTOBER", 
            "NOVEMBER", "DECEMBER"};
	
	public static void main(String[] args) {
		
		boolean cont =true;
		Scanner input = new Scanner(System.in);
		while(cont) {
			System.out.println("===============================");
			System.out.println("Financial Reports and Analytics");
			System.out.println("===============================");
			System.out.println("1.	View Income Report");
			System.out.println("2.	View Expenses Report");
			System.out.println("3.	View Cash Flow");
			System.out.println("4.	View Budget Performance");
			System.out.println("5.	Main Menu");
			System.out.println("===============================");
			System.out.print("Please enter your choice: ");
			
			int choice;
			if(input.hasNextInt()) {
				choice = input.nextInt();
			}else{
				input.next();
				 System.out.println("Invalid input. Please enter a number between 1 and 5.");
		            continue;
		        }
			
		
			switch (choice)
			{
				case 1:
					IncomeReport ir = new IncomeReport();
					handleIncomeReport(input,ir);
					cont = askReturnMainPage(input);
					break;
				case 2:
					ExpensesReport er = new ExpensesReport();
					handleExpensesReport(input,er);
					cont = askReturnMainPage(input);
					break;
					
				case 3:
					handleCashFlowReport(input);
					cont = askReturnMainPage(input);
					break;
				case 4:
					handleBudgetPerformanceReport(input);
					cont = askReturnMainPage(input);
					break;
				case 5:
					System.out.println("Returning to Main Menu...");
					cont = false;
				    break;
	
					
				default:
					System.out.println("Invalid input. Please enter a number between 1 and 4.");
					
			}
	}

	}
	
	
	
	private static boolean askReturnMainPage(Scanner input) {
		System.out.println("");
		System.out.println("=======================================");
		System.out.print("Continue to view other report (y/n) : ");      // To prompts user to continue view other reports or return to main menu
		String viewCont = input.next().toUpperCase();
		System.out.println("");
		if (viewCont.equals("N")) {
			System.out.println("Returning to Main Menu...");
			return false;
		}else if (viewCont.equals("Y")) {
            return true;
        } else {
        	System.out.println("Invalid input. Please enter 'y' or 'n'.");
            return askReturnMainPage(input); 
        }

		
	}
	
	private static void handleIncomeReport(Scanner input,IncomeReport ir) {
		System.out.println("===============================");
		System.out.println("\tINCOME REPORT\t");
		System.out.println("===============================");
		System.out.println("1.	View Overall Statistics");
		System.out.println("2.	View Monthly Statistics");
		System.out.println("===============================");
		
		int incomeReportChoice;
		do {
			System.out.print("Please enter your choice: ");


			incomeReportChoice = input.nextInt();
			input.nextLine();
			if (incomeReportChoice == 1 || incomeReportChoice ==2) {
				break;
			}else {
				System.out.println("Invalid input. Please enter a number between 1 and 2.");
				System.out.println("");
			}
		}while(true);
		
        if (incomeReportChoice == 1) {
        	System.out.println("=======================================");
			System.out.println("\tOVERALL INCOME REPORT\t");
			System.out.println("=======================================");
			ir.CalculateOverallIncome();
			
			System.out.println("========= BY CATEGORY =========");
			ir.CalculateByCategoryIncome("SALARY");
			ir.CalculateByCategoryIncome("RENTAL");
			ir.CalculateByCategoryIncome("INTEREST");
			ir.CalculateByCategoryIncome("COMMISION");
        } else if (incomeReportChoice == 2) {
        	System.out.println("=======================================");
			System.out.println("\tMONTH INCOME REPORT\t");
			System.out.println("=======================================");
			
			String incomePeriod;
			
			do {
	        	System.out.print("Enter Month with Year (MM/YYYY): ");
	        	incomePeriod = input.next();
	        	input.nextLine();
	        	
	        	if (isValidDateFormat(incomePeriod)) {
	        		break;
	        	}else {
	                System.out.println("Invalid date format. Please enter a valid MM/YYYY.");
	                System.out.println("");
	            }
	        } while (true);
			
			
            int incomeMonth = Integer.parseInt(incomePeriod.substring(0, 2));
            int incomeYear = Integer.parseInt(incomePeriod.substring(3, 7));
            ir.CalculateMonthlyIncome(incomeMonth, incomeYear);
            System.out.println("");
            
            System.out.println("========= BY CATEGORY =========");
            ir.CalculateMonthlyIncomeByCategory("SALARY", incomeMonth, incomeYear);
            System.out.println("");
            ir.CalculateMonthlyIncomeByCategory("RENTAL", incomeMonth, incomeYear);
            System.out.println("");
            ir.CalculateMonthlyIncomeByCategory("INTEREST", incomeMonth, incomeYear);
            System.out.println("");
            ir.CalculateMonthlyIncomeByCategory("COMMISION", incomeMonth, incomeYear);
            System.out.println("");
             
        } 
        
    }
            
		
	private static void handleExpensesReport(Scanner input, ExpensesReport er) {
        System.out.println("===============================");
        System.out.println("\tEXPENSES REPORT\t");
        System.out.println("===============================");
        System.out.println("1. View Overall Statistics");
        System.out.println("2. View Monthly Statistics");
        System.out.println("===============================");
        
        
        int expensesReportChoice;
        do {
        	System.out.print("Please enter your choice: ");
        	
            expensesReportChoice = input.nextInt();
            input.nextLine(); 
            
            if (expensesReportChoice == 1 || expensesReportChoice ==2) {
				break;
			}else {
				System.out.println("Invalid input. Please enter a number between 1 and 2.");
				System.out.println("");
			}
		}while(true);

        if (expensesReportChoice == 1) {
            System.out.println("=======================================");
            System.out.println("\tOVERALL EXPENSES REPORT\t");
            System.out.println("=======================================");
            er.CalculateOverallExpenses();
            
            System.out.println("========= BY CATEGORY =========");
            er.CalculateByCategoryExpenses("FOOD");
            er.CalculateByCategoryExpenses("GROCERIES");
            er.CalculateByCategoryExpenses("HEALTH");
            er.CalculateByCategoryExpenses("TRANSPORTATION");
            er.CalculateByCategoryExpenses("LEISURE");
        } else if (expensesReportChoice == 2) {
            System.out.println("=======================================");
            System.out.println("\tMONTH EXPENSES REPORT\t");
            System.out.println("=======================================");
            
            String expensesPeriod;
            
            do {
            	System.out.print("Enter Month with Year (MM/YYYY): ");
            	expensesPeriod = input.nextLine();
            	
            	if (isValidDateFormat(expensesPeriod)) {
	        		break;
	        	}else {
	                System.out.println("Invalid date format. Please enter a valid MM/YYYY.");
	                System.out.println("");
	            }
	        } while (true);
            	
            
            
            int expensesMonth = Integer.parseInt(expensesPeriod.substring(0, 2));
            int expensesYear = Integer.parseInt(expensesPeriod.substring(3, 7));
            
            System.out.println("=======================================");
            System.out.println("\t" + MONTHDESC[expensesMonth] + " EXPENSES REPORT\t");
            System.out.println("=======================================");
            er.CalculateMonthlyExpenses(expensesMonth, expensesYear);
            System.out.println("");
            
            System.out.println("========= BY CATEGORY =========");
            er.CalculateMonthlyExpensesByCategory("FOOD", expensesMonth, expensesYear,true);
            System.out.println("");
            er.CalculateMonthlyExpensesByCategory("GROCERIES", expensesMonth, expensesYear,true);
            System.out.println("");
            er.CalculateMonthlyExpensesByCategory("HEALTH", expensesMonth, expensesYear,true);
            System.out.println("");
            er.CalculateMonthlyExpensesByCategory("TRANSPORTATION", expensesMonth, expensesYear,true);
            System.out.println("");
            er.CalculateMonthlyExpensesByCategory("LEISURE", expensesMonth, expensesYear,true);
        } 
    }
		
	
	private static void handleCashFlowReport(Scanner input) {
        System.out.println("=======================================");
        System.out.println("\tCASH FLOW REPORT\t");
        System.out.println("=======================================");
       
        String cashFlowPeriod;
        
        do {
	        System.out.print("Enter Month with Year (MM/YYYY): ");
	        
	        cashFlowPeriod = input.next();
	        input.nextLine(); 
	        
	        if (isValidDateFormat(cashFlowPeriod)) {
        		break;
        	}else {
                System.out.println("Invalid date format. Please enter a valid MM/YYYY.");
                System.out.println("");
            }
        } while (true);
	        

        
        int cashFlowMonth = Integer.parseInt(cashFlowPeriod.substring(0, 2));
        int cashFlowYear = Integer.parseInt(cashFlowPeriod.substring(3, 7));
        
        System.out.println("=======================================");
        System.out.println("\t" + MONTHDESC[cashFlowMonth] + " CASH FLOW REPORT\t");
        System.out.println("=======================================");
        CashFlow cf = new CashFlow();
        System.out.println("");
        cf.CalculateMonthCashFlow(cashFlowMonth, cashFlowYear);
        
    }

	private static final String[] BUDGETCATEGORY = {"FOOD", "GROCERIES", "HEALTH", "LEISURE", "TRANSPORTATION"};
	
	private static void handleBudgetPerformanceReport(Scanner input) {
		System.out.println("=======================================");
        System.out.println("\tBUDGET PERFORMANCE REPORT\t");
        System.out.println("=======================================");
       
        String budgetPerformancePeriod;
       
        do {
        	System.out.print("Enter Month with Year (MM/YYYY): ");
        	budgetPerformancePeriod = input.next().trim();
        	input.nextLine();
        	
        	if (isValidDateFormat(budgetPerformancePeriod)) {
        		break;
        	}else {
                System.out.println("Invalid date format. Please enter a valid MM/YYYY.");
                System.out.println("");
            }
        } while (true);
        
        System.out.println("");
        System.out.println("========================================================");
        System.out.println("| FOOD | GROCERIES | HEALTH | LEISURE | TRANSPORTATION |");
        System.out.println("========================================================");
        
        String budgetPerformanceCategory;
        boolean isValidCategory = false;
        
        do {
	        System.out.print("Enter a Category : ");
	              
	        budgetPerformanceCategory = input.next().toUpperCase();
	        input.nextLine(); 
	        
	        for (String category : BUDGETCATEGORY) {
	            if (category.equals(budgetPerformanceCategory)) {
	                isValidCategory = true;
	                break;
	            }
	        }
       
	        
	        if(!isValidCategory) {
	        	System.out.println("Invalid category. Please enter a valid category from the list.");
	        	System.out.println("");
	        }
        } while (!isValidCategory);
        
        System.out.println("");
        
        int budgetPerformanceMonth = Integer.parseInt(budgetPerformancePeriod.substring(0, 2));
        int budgetPerformanceYear = Integer.parseInt(budgetPerformancePeriod.substring(3, 7));
            
        System.out.println("========================================================");
        System.out.println("\t" + MONTHDESC[budgetPerformanceMonth] + " BUDGET PERFORMANCE REPORT\t");
        System.out.println("========================================================");

        BudgetPerformance bf = new BudgetPerformance();
        bf.CalculateMonthBudgetPerformance(budgetPerformanceMonth, budgetPerformanceYear,budgetPerformanceCategory);
        
	}
	
		private static boolean isValidDateFormat(String date) {
	        //Check if the length of the date is exactly 7 character
			if (date.length() != 7) {
	            return false;
	        }
	        String[] parts = date.split("/");
	        if (parts.length != 2) {
	            return false;
	        }
	        
	        if (parts[0].length() != 2 || parts[1].length()!=4) {
	        	return false;
	        }
	        
	        
	        try {
	            int month = Integer.parseInt(parts[0]);
	            int year = Integer.parseInt(parts[1]);
	            
	            
	            // Check if month is between 1 and 12
	            if (month < 1 || month > 12) { 
	                return false;
	            }
	            
	            
	            // Check if year is exactly, 4digits
	            if (year < 1000 || year >9999) {
	            	return false;
	            }
	            
	        } catch (NumberFormatException e) {
	            return false;
	        }
	        return true;
	    }
	

            
         
}
