package com.cg.basic.coding;

import java.util.Arrays;

import java.util.List;
import java.util.Optional;
public class LongestString 
{
public static void main(String[] args) {
	
	List<String> words=Arrays.asList("hello", "world", "java", "stream","api","Abhijeet");
	
	Optional<String> longestString=words.stream().max((s1,s2)-> Integer.compare(s1.length(),s2.length()));
	
	longestString.ifPresent(word-> System.out.println("Longest String : " +word));
}
}
