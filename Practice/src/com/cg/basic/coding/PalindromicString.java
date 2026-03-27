package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PalindromicString 
{
public static void main(String[] args) {
	List<String> words =Arrays.asList("madam", "racecar", "hello", "world", "level");
	
	List<String> palandromicList=words.stream().filter(word-> word.equals(new StringBuilder(word).reverse().toString()))
			                      .collect(Collectors.toList());
	
	System.out.println("Palindrome Strings are =" +palandromicList);
	
	
	
	
}
}
