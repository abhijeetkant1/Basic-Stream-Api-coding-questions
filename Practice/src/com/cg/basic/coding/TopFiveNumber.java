package com.cg.basic.coding;


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TopFiveNumber 
{
public static void main(String[] args) {
	
	List<Integer> number=Arrays.asList(10,20,40,50,20,100,45,35);
	
	List<Integer> numberTop=number.stream().sorted(Comparator.reverseOrder())
			.limit(5).collect(Collectors.toList());
	System.out.println("Top five integer from list are "+numberTop);
	
}
}

//sorted((a,b)-> b-a)