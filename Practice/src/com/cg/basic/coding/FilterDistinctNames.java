package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterDistinctNames 
{
public static void main(String[] args) {
	
	List<String> names=Arrays.asList("Alice", "Alex", "Bob", "Alice", "Ann","Ann", "Bob");
	//char filterLetter='B';
	
	//List<String> filterNames=names.stream().filter(n->n.startsWith(String.valueOf(filterLetter)))
	List<String> filterNames=names.stream().filter(n->n.startsWith("A"))
			.distinct().collect(Collectors.toList());
	System.out.println("Filter Distinct Names are: "+filterNames);
	
}
}
