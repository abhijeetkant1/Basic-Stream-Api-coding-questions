package com.cg.basic.coding;


import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class SecondLargest {

	public static void main(String[] args) {
		
		int [] number= {100,25,35,20,5};
		
		Optional<Integer> secondLargestNumber=Arrays.stream(number)
				.boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		
		if(secondLargestNumber.isPresent())
		{
			System.out.println("Second largest number is " +secondLargestNumber.get());
		}
		else {
			System.out.println("Array does not have second highest number");
			}
		}
	}
