package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


class Employees
{
	private int id;
	private String name;
	

public Employees(int id,String name)
{
	this.id=id;
	this.name=name;
}

public int getId()
{
	return id;
}
public String getName()
{
	return name;
}
}



public class ListToMapExample 
{
public static void main(String[] args) {
	
	List<Employees> employees=Arrays.asList(
			new Employees(101,"Bob"),
			new Employees(102, "Alice"),
			new Employees(103, "Charlie"),
			new Employees(104, "David")
			);
	
Map<Integer, String> employeeMap=employees.stream().collect(Collectors.toMap(Employees::getId,Employees::getName));

	employeeMap.forEach((id,name)-> System.out.println(id+"-> "+name));

}
}


