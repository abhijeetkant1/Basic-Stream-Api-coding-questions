package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CommonElement {
	
	public static void main(String[] args) {
		
		List<Integer> list1=Arrays.asList(1,2,3,6,5,6);
		List<Integer> list2=Arrays.asList(5,6,7,8,9,10);
		
		list1.stream().filter(list2::contains).collect(Collectors.toSet())
		.forEach(System.out::println);
		
	}

}


