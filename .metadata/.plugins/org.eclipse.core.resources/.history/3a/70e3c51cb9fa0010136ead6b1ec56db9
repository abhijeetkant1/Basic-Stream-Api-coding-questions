package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DuplicateMultiplierStream {
	
public static void main(String[] args) {
	
	List<Integer> numbers = Arrays.asList(2, 3, 5, 5, 3,3, 7, 2, 5, 8);
	
	int product=numbers.stream().collect(Collectors.groupingBy(n->n, Collectors.counting()))
			.entrySet().stream().filter(entry->entry.getValue()>1)
			.mapToInt(Map.Entry::getKey)
			.reduce(1, (a,b)->a*b);

	System.out.println("product of duplicate number are :" +product);
		

	}
}
