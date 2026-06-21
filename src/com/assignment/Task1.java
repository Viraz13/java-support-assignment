package com.assignment;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;



public class Task1 {
	
	public List<LoanAccount>getOverdueLoans(List<LoanAccount>accounts){
		List<LoanAccount>
		result=new ArrayList<>();
		// FIX: was 'null' — caused NPE(null pointer exception) on result.add(), and silently returned null 
		//instead of an empty list when no accounts matched
		
		for(LoanAccount account : accounts) {
			if(account.getDueDate()!=null && account.getDueDate().before(new Date())) {
				// FIX: getDueDate() can be null for restructured accounts — 
				//added null check to prevent NPE
				if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
			}
		}
		
		   return result;
	}
	
  

}
