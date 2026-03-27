package com.cg.basic.coding;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.*;

public class EvenNumber 
{
public static void main(String[] args) {
	
	List<Integer> a1=Arrays.asList(1,2,4,6,7,8,10,14,16);
	List<Integer> even=a1.stream().filter(n-> n%2==0).collect(Collectors.toList());
	List<Integer> cube=a1.stream().map(i->i*i*i).filter(i->i>15).collect(Collectors.toList());
	System.out.println("Cube of the number which is greater than 15="+cube);
	System.out.println("Even Elements=" +even);
	
	//  Find the Sum of All Even Numbers in a List
	int sumOfEven=a1.stream().filter(e->e%2==0).mapToInt(Integer::intValue).sum();

	System.out.println("Sum of Sum of Even number "+sumOfEven);
	
}
}