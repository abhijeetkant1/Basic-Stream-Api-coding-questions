package com.cg.basic.coding;


import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


public class CharacterFrequency {
	
	public static void main(String[] args) {
		
		
		
	 String input="Hello World";
		// this printing whitespace
		
		
		//IntStream stream=input.chars();
		Map<Character, Long> countFrequency= input.chars().mapToObj(e-> (char)e)
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(countFrequency);
		
		// other way without whitespace
		
//		Map<Character, Long>  frequency =input.chars().filter(c -> !Character.isWhitespace(c)).mapToObj(c-> Character.toLowerCase((char)c))
//				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));	
	
	//	follow this 
		System.out.println("This printing without whitespace ");
		
Map<Character, Long>  characterFrequency= input.chars().filter(c-> c!=' ').mapToObj(c-> (char)c )
			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
			
		System.out.println("Frequency of character ="+characterFrequency);
	}

}
