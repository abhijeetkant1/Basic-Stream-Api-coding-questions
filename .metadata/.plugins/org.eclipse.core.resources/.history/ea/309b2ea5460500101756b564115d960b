package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterFrequencyList 
{
	public static void main(String[] args) 
	{
	List<String> input =Arrays.asList("abc", "abc", "def", "xyz");
	
	Map<String, Long> frequency=input.stream()
			  .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
	System.out.println("Frequency of Character: "+frequency);
	}
}
