package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class MainAverage {
	
	public static void main(String[] args) 
	{
	
List<Employee> list=Arrays.asList(
		
		new Employee(101, "A", 20000),
		new Employee(102, "B", 25000),
		new Employee(103, "C", 50000),
		new Employee(104, "D", 60000)
		);
       
OptionalDouble averageSalary=list.stream().mapToDouble(Employee::getSalary).average();


if(averageSalary.isPresent())
{
		System.out.println("Average salary of Employee are :"+averageSalary);
}
else {
	System.out.println("No employee in this list");
}
		
	}
}

class Employee
{
	private int id;
	private String name;
	private double salary;
	
	
	public Employee(int id, String name,double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
		
	}
	
	public double getSalary()
	{
		return salary;
	}
}