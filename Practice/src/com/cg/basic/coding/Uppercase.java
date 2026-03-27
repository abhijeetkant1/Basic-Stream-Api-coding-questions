package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Uppercase 
{
	public static void main(String[] args) {
		
		List<String> fruitList=Arrays.asList("apple","banana","orange");
		
		fruitList.stream().map(i->i.toUpperCase()).forEach(System.out::println);
		
		fruitList.stream().map(i->i.toLowerCase()).forEach(System.out::println);
		
		fruitList.stream().filter(i-> i.startsWith("a")).forEach(System.out::println);
		
			
			
	List<String> upperCaseList= fruitList.stream().map(String::toUpperCase)
			                    .collect(Collectors.toList());
	
	System.out.println("After converting List of String in UpperCase " +upperCaseList);
	
	}

}
