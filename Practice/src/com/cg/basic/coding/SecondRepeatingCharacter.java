package com.cg.basic.coding;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SecondRepeatingCharacter 
{

	public static void main(String[] args) {
		
		String input= "bebarahgava";
		
		Optional<Character> secondRepeating=input.chars()
				.mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream()
				.filter(entry-> entry.getValue()>1)
				.skip(1)
				.map(Map.Entry::getKey)
				.findFirst();
		
		secondRepeating.ifPresentOrElse(
	
			charcter -> System.out.println("Second repeated charcter is :" +charcter ),
			()-> System.out.println("No repeated charcter present")
		
		);
	}
}
