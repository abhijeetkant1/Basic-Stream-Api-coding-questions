package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlattenSingleList 
{

	public static void main(String[] args) {
		
		List<List<Integer>> flattenList = Arrays.asList(
				Arrays.asList(1,2,3,4),
				Arrays.asList(2,3,4,6),
				Arrays.asList(4,6,7,8)
				);
		List<Integer> list =flattenList.stream().flatMap(List::stream).collect(Collectors.toList());
		
		System.out.println("Flatten List are =" +list);
	}
}
