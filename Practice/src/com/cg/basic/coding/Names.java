package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Names {
	//  How to find only duplicate elements with its count from the String ArrayList in Java8? 
	
	public static void main(String[] args) {
		
		List<String> nameList=Arrays.asList("AA","BB","CC","AA","CC");
		
		Map<String, Long> nameCountList=nameList.stream()
	                 .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
	                 .entrySet()
	                 .stream()
	                 .filter(entry-> entry.getValue()>1)
	                 .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
		
		System.out.println(nameCountList);
	
	}

}
