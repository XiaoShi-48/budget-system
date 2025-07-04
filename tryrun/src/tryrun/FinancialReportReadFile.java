package tryrun;

import java.io.*;
import java.util.*;

public class FinancialReportReadFile {
	public static void loadFile(String fileName, ArrayList<String[]> dataList) {
		String line;
		try {
			
			Scanner reader = new Scanner(new File(fileName+".txt"));
			while(reader.hasNextLine()) {
				line = reader.nextLine().trim();
				
				 if (line.isEmpty()) {
	                    continue; 
	                }
				 
				String[] parts;
				if (fileName.equals("BudgetList")){
					parts = line.split(" ");
					dataList.add(parts);

					
				}else {
				
					parts = line.split("  ");
					
					for(int i=0; i <parts.length; i++)
					{
						 if (parts[i].startsWith("Date: ")) {
			                    parts[i] = parts[i].substring(6).trim(); 
			                } else if (parts[i].startsWith("Amount: RM")) {
			                    parts[i] = parts[i].substring(10).trim(); 
			                } else if (parts[i].startsWith("Category: ")) {
			                    parts[i] = parts[i].substring(10).trim();
			                }
					}
					
					dataList.add(parts);
				}
			}
			reader.close();
			
			
		} catch(IOException exc){
			System.out.println("File error: " + exc.getMessage());
		}
	}	
}
