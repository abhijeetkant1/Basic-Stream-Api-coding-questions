package com.cg.sceanario.coding;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CustomerOrderProcessing 
{

	public static void main(String[] args) {
		
		List<Order> orders=Arrays.asList(
				new Order("C001", 250.0, "completed"),
				new Order("C002", 251.0, "completed"),
				new Order("C003", 252.0, "pending"),
				new Order("C004", 253.0, "completed"),
				new Order("C005", 254.0, "pending")	
				);
		calculateTotalCompletedAmount(orders);
	}
	
	public static void calculateTotalCompletedAmount(List<Order> orders)
	{
		Map<String, Double> totalOrders=orders.stream().filter(Order-> "completed".equalsIgnoreCase(Order.getStatus()))
				.collect(Collectors.groupingBy(Order::getCustomerId, Collectors.summingDouble(Order::getAmount)));
	
	totalOrders.forEach((customerID,totalAmount)->
	{
System.out.println("CustomerID: " +customerID);
System.out.println("Total Order amount: " +totalAmount);
	});

	}
}


class Order
{
	private String customerId;
	private double amount;
	private String status;
	public String getCustomerId() {
		return customerId;
	}
	public double getAmount() {
		return amount;
	}
	
	public String getStatus() {
		return status;
	}
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Order(String customerId, double amount, String status) {
		super();
		this.customerId = customerId;
		this.amount = amount;
		this.status = status;
	}
	@Override
	public String toString() {
		return "Order [customerId=" + customerId + ", amount=" + amount + ", status=" + status + "]";
	}
	
	
	
}