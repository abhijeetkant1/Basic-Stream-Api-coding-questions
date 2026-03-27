package com.cg.sceanario.coding;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BankingApplication 
{
public static void proccesTransactions(List<Transaction> transactions)
{
	Map<String,Map<String, Double>> accountSummary = transactions.stream().collect(Collectors.groupingBy(Transaction::getAcountId,
			Collectors.groupingBy(Transaction::getType,Collectors.summingDouble(Transaction::getAmount))));

accountSummary.forEach((accountId,summary)-> {
	
double totalDebit=summary.getOrDefault("debit", 0.0);
double totalCredit= summary.getOrDefault("credit", 0.0);

System.out.println("Account Id: "   +accountId);
System.out.println("Total Debit: "  +totalDebit);
System.out.println("Total Credit: " +totalCredit);
System.out.println("--------------------------");

	
});
}

public static void main(String[] args) {
	
	List<Transaction> transactions=Arrays.asList(
			
		new Transaction("A123", "debit", 200.0),
		new Transaction("A1234", "debit", 2000.0),
		new Transaction("A1235", "debit", 2008.0),
		new Transaction("A1236", "debit", 2004.0),
		new Transaction("A1237", "debit", 2005.0)
				);
		
proccesTransactions(transactions);
}
}
class Transaction
{
	private String acountId;
	private String type;
	private double amount;
	
	

	public Transaction(String acountId, String type, double amount) {
		super();
		this.acountId = acountId;
		this.type = type;
		this.amount = amount;
	}
	public String getAcountId() {
		return acountId;
	}
	
	public String getType() {
		return type;
	}
	
	public double getAmount() {
		return amount;
	}
	
	public Transaction() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Transaction [acountId=" + acountId + ", type=" + type + ", amount=" + amount + "]";
	}
	
	
}
