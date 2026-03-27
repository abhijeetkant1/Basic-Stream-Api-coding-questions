package com.cg.basic.coding;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;



public class FirstNonRepetedCharacter 
{
public static void main(String[] args) 
{
	
	//for character 
//List<Character> input= Arrays.asList('a','b','c','a','c','d','e');
//
//
//Optional<Character> firstNonRepeated=input.stream()
//                  .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
//                  .entrySet()
//                  .stream()
//                  .filter(entry-> entry.getValue()==1)
//                  .map(Map.Entry::getKey)
//                  .findFirst();
//
//firstNonRepeated.ifPresentOrElse(
//		
//		character -> System.out.println("First non-repeated character " +character),
//		() -> System.out.println("No non repeated character found")
//		);

// for String firstNonRepeated from a string(getValue==1)
//	for String first Repeated from a string(getValue>1)
	

String input= "Hello world";

Character firstNonRepeated=input.chars().mapToObj(c->(char)c)
                          .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap:: new, Collectors.counting()))
                          .entrySet()
                          .stream()
                          .filter(entry -> entry.getValue()==1)
                          .map(Map.Entry::getKey)
                          .findFirst()
                          .orElse(null);

 System.out.println("First non-repeated char: "+firstNonRepeated);
}
}
