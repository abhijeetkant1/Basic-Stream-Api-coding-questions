package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;


public class StringArraySortingToStream 
{
public static void main(String[] args) 
 {
	
	//String [] fruits={"Apple","banana","Orange","grapes"};
	//Stream<String> sortedString=Arrays.stream(fruits).sorted();
    //sortedString.forEach(System.out::println);
	
	
	List<String> element=Arrays.asList("Apple","banana","Orange","grapes","12344");
	
	long countElement=element.stream().count();
	
	System.out.println(countElement);
	
	
	
}
}
