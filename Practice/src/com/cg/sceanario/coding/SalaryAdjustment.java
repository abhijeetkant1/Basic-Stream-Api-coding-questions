package com.cg.sceanario.coding;

import java.util.Arrays;
import java.util.List;

public class SalaryAdjustment 
{

	public static void main(String[] args) 
	{
	List<Employee> employee=Arrays.asList(
			
			new Employee(1,"Abhijeet",30000.0,4.5),
			new Employee(2,"Abhi",31000.0,4.5),
			new Employee(3,"Ab",32000.0,5.0),
			new Employee(4,"Mani",33000.0,5.0),
			new Employee(5,"Mni",30000.0,4.5),
			new Employee(6,"Mniii",30000.0,5.0)
			);
	
	System.out.println("Salary before adjustment");
	employee.forEach(System.out::println);
	
	adjustSalary(employee, 10, 4.0);
	
	System.out.println("Salary after Adjustment");
	employee.forEach(System.out::println);
	}
	
	public static void adjustSalary(List<Employee> employees, double percentage, double threshold) 
	{
	
		employees.stream()
		.filter(emp->emp.getPerformanceRatting()> threshold)
		.forEach(emp-> emp.setSalary(emp.getSalary()*(1+percentage/100)));
		
	}
	
}


class Employee
{
	private int id;
	private String name;
	private double salary;
	private double performanceRatting;
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public double getPerformanceRatting() {
		return performanceRatting;
	}
	public void setPerformanceRatting(double performanceRatting) {
		this.performanceRatting = performanceRatting;
	}
	public Employee(int id, String name, double salary, double performanceRatting) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.performanceRatting = performanceRatting;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", performanceRatting="
				+ performanceRatting + "]";
	}
		
	
	
	
	
}
