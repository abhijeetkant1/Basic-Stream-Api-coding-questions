package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;

public class StartWithOne {
	
	public static void main(String[] args) {
		
		List<Integer> l1=Arrays.asList(1,11,23,2,3,4,5,6,7,13);
		l1.stream().map(i->i+"").filter(n->n.startsWith("1")).forEach(System.out::println);
		
	}

}
