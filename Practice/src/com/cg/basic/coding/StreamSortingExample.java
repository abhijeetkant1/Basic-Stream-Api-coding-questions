package com.cg.basic.coding;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamSortingExample 
{

public static void main(String[] args) {
	
	List<Integer> numbers=Arrays.asList(20,10,1,2,4,8,4);
	
	List<Integer> sortAccending=numbers.stream().sorted().collect(Collectors.toList());
	
	List<Integer> sortDeccending =numbers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
	
	System.out.println("Sorted integer in accending order :"+sortAccending );
	System.out.println("Sorted integer in deccending order :"+sortDeccending);
}
}
