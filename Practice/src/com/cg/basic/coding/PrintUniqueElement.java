package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class PrintUniqueElement 
{
public static void main(String[] args) {
	
	List<Integer> number=Arrays.asList(1,2,3,4,2,5,6,1,10);
	Set<Integer> uniqueNumber=number.stream().collect(Collectors.toSet());
	
	System.out.println("Unique Element from list are : " +uniqueNumber);
}
}
