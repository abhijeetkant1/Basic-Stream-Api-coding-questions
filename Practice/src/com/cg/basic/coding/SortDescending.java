package com.cg.basic.coding;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortDescending 
{

	public static void main(String[] args) {
		
		List<Integer> list=Arrays.asList(1,3,5,7,2,10,15);
		
	list.stream().sorted(Collections.reverseOrder()).forEach(System.out::println);
	}
}
