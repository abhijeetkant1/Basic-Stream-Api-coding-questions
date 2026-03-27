package com.cg.basic.coding;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class MaxString 
{
public static void main(String[] args) {
	
	List<String> list =Arrays.asList("a","ab","abc","abcd","abcgdf");
	
	Optional<String> maxLength =list.stream().map(i->i.toUpperCase()).sorted(Comparator.comparingInt(String::length).reversed()).findFirst();
System.out.println(maxLength);
}
}



/* 
 I have list of String.
 
	"a","ab","abc","abcd"
	Convert all string in capital and find the string with max length
*/